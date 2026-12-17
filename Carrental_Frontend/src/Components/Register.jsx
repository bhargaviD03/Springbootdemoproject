import React from 'react'
import { useState } from 'react';
import './Register.css';
import axios from 'axios';

export default function Register() {

    const [adminid, setAdminid] = useState('');
    const [name, setName] = useState('');
    const [age, setAge] = useState('');
    const [role, setRole] = useState('');
    const [password, setPassword] = useState('');

    const handleSubmit = async (e) => {
        e.preventDefault();
       
        const inputData={
            adminid,
            name,
            age,
            role,
            password
        };
        try {
            const response = await axios.post("http://localhost:8080/admin/register", inputData);
            console.log(response.data);
            const result = await response.data;
            if (result == "Registration Successful") {
                alert("Registration is Successful")
            } else {
                alert(result.message)
            }
        }
        catch(error){
            console.error('Error registering student:', error);
            alert('Error registering student. Please try again.');
        }
    };
  return (
    <form className='register' onSubmit={handleSubmit}>
      <h2>Register</h2>
          <h1>Admin Registration</h1>
            <input className='input-field'
                type="text"
        placeholder="Admin ID"
        onChange={(e) => setAdminid(e.target.value)}
      />
            <input className='input-field'
                   type="text"
                   placeholder="Name"
                   onChange={(e) => setName(e.target.value)}
            />
      <input className='input-field'
        type="number"
        placeholder="Age"
        onChange={(e) => setAge(e.target.value)}
      />
      <input className='input-field'
        type="text"
        placeholder="Role"
        onChange={(e) => setRole(e.target.value)}
      />
            <input className='input-field'
        type="password"
        placeholder="Password"
        onChange={(e) => setPassword(e.target.value)}
      />
      <button type="submit">Register</button>
    </form>
  )
}
