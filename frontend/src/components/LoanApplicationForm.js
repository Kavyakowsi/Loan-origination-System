import React, { useState, useEffect } from 'react';
import api from '../api/api';

export default function LoanApplicationForm() {
  const [app, setApp] = useState({ applicantId: '', productId: '', amountRequested: '', termMonths: '' });
  const [applicants, setApplicants] = useState([]);
  const [products, setProducts] = useState([]);

  useEffect(() => {
    api.get('/applicants').then(res => setApplicants(res.data)).catch(()=>{});
    api.get('/products').then(res => setProducts(res.data)).catch(()=>{});
  }, []);

  const submit = async () => {
    try {
      await api.post('/applications/submit', {
        applicantId: parseInt(app.applicantId),
        productId: parseInt(app.productId),
        amountRequested: parseFloat(app.amountRequested),
        termMonths: parseInt(app.termMonths)
      });
      alert('Application submitted');
    } catch (e) {
      alert('Error submitting application');
    }
  };

  return (
    <div style={{ border: '1px solid #ddd', padding: 10, borderRadius: 6 }}>
      <h3>Submit Loan Application</h3>
      <select onChange={e => setApp({...app, applicantId: e.target.value})}>
        <option value=''>Select Applicant</option>
        {applicants.map(a => <option key={a.id} value={a.id}>{a.firstName} {a.lastName} (#{a.id})</option>)}
      </select><br/>
      <select onChange={e => setApp({...app, productId: e.target.value})}>
        <option value=''>Select Product</option>
        {products.map(p => <option key={p.id} value={p.id}>{p.name} - {p.minAmount} to {p.maxAmount}</option>)}
      </select><br/>
      <input placeholder='Amount' onChange={e => setApp({...app, amountRequested: e.target.value})} /> <br/>
      <input placeholder='Term months' onChange={e => setApp({...app, termMonths: e.target.value})} /> <br/>
      <button onClick={submit}>Submit Application</button>
    </div>
  );
}
