import React, { useState } from 'react';
import api from '../api/api';

export default function ApplicantForm() {
  const [data, setData] = useState({ firstName: '', lastName: '', email: '', phone: '', annualIncome: '', dateOfBirth: '' });

  const submit = async () => {
    try {
      await api.post('/applicants', {
        firstName: data.firstName,
        lastName: data.lastName,
        email: data.email,
        phone: data.phone,
        annualIncome: parseFloat(data.annualIncome || 0),
        dateOfBirth: data.dateOfBirth
      });
      alert('Applicant added');
    } catch (e) {
      alert('Error adding applicant');
    }
  };

  return (
    <div style={{ border: '1px solid #ddd', padding: 10, borderRadius: 6 }}>
      <h3>Add Applicant</h3>
      <input placeholder='First name' onChange={e => setData({...data, firstName: e.target.value})} /> <br/>
      <input placeholder='Last name' onChange={e => setData({...data, lastName: e.target.value})} /> <br/>
      <input placeholder='Email' onChange={e => setData({...data, email: e.target.value})} /> <br/>
      <input placeholder='Phone' onChange={e => setData({...data, phone: e.target.value})} /> <br/>
      <input placeholder='Annual Income' onChange={e => setData({...data, annualIncome: e.target.value})} /> <br/>
      <input type='date' onChange={e => setData({...data, dateOfBirth: e.target.value})} /> <br/>
      <button onClick={submit}>Save Applicant</button>
    </div>
  );
}
