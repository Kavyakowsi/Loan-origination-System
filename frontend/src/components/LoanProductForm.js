import React, { useState } from 'react';
import api from '../api/api';

export default function LoanProductForm() {
  const [p, setP] = useState({ name: '', minAmount: '', maxAmount: '', baseInterestRate: '' });

  const submit = async () => {
    try {
      await api.post('/products', {
        name: p.name,
        minAmount: parseFloat(p.minAmount || 0),
        maxAmount: parseFloat(p.maxAmount || 0),
        baseInterestRate: parseFloat(p.baseInterestRate || 0)
      });
      alert('Product added');
    } catch (e) {
      alert('Error adding product');
    }
  };

  return (
    <div style={{ border: '1px solid #ddd', padding: 10, borderRadius: 6, marginTop: 10 }}>
      <h3>Add Loan Product</h3>
      <input placeholder='Name' onChange={e => setP({...p, name: e.target.value})} /> <br/>
      <input placeholder='Min amount' onChange={e => setP({...p, minAmount: e.target.value})} /> <br/>
      <input placeholder='Max amount' onChange={e => setP({...p, maxAmount: e.target.value})} /> <br/>
      <input placeholder='Interest rate' onChange={e => setP({...p, baseInterestRate: e.target.value})} /> <br/>
      <button onClick={submit}>Save Product</button>
    </div>
  );
}
