"use client";

import {useState} from "react";
import axios from "axios";
export default function AddChapter(props: any) {
  console.log("props = ", props.props);
    const [images, setImages] = useState<any>([]);
    const [jsonData, setJsonData] = useState({
        title: "Kiếm sĩ Zoro",
        bookId: props.props.id
    });

    const handleImageChange = (e:any) => {
        // Handle image file selection
        const selectedImages = Array.from(e.target.files);
        setImages(selectedImages);
    };
    const handleSubmit = async () => {
        try {
            const formData = new FormData();

            // Append images to FormData
            images.forEach((image:any, index:number) => {
                formData.append(`files`, image);
            });

            // Append JSON data to FormData
            formData.append('model', JSON.stringify(jsonData));

            // Send POST request to the server
            const response = await axios.post('http://localhost:8080/api/chapter', formData, {
                headers: {
                    'Content-Type': 'multipart/form-data',
                },
            });
            if(response.status === 200) {
                alert("done");
            }
            // Handle the response as needed
            console.log(response.data);
        } catch (error) {
            // Handle errors
            console.error('Error sending data to the server:', error);
        }
    };

  return (
    <>
      <div className="add_chapter_container">
        <div>Thêm chapter cho sách : {props.props.title}</div>
          <input type="file" multiple onChange={handleImageChange} />
          <button style={{color: "black"}} onClick={handleSubmit}>Submit</button>
      </div>
    </>
  );
}
