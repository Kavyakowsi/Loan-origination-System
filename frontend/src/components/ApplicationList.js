import React, { useEffect, useState } from 'react';
import api from '../api/api';

export default function ApplicationList() {
  const [apps, setApps] = useState([]);

  useEffect(() => {
    api.get('/applications').then(res => setApps(res.data)).catch(()=>{});
  }, []);

  return (
    <div style={{ border: '1px solid #ddd', padding: 10, borderRadius: 6, marginTop: 10 }}>
      <h3>Loan Applications</h3>
      {apps.length === 0 && <p>No applications yet</p>}
      {apps.map(a => (
        <div key={a.id} style={{ borderBottom: '1px solid #eee', padding: 6 }}>
          <strong>#{a.id}</strong> — Amount: {a.amountRequested} — Status: {a.status} — ApplicantId: {a.applicantId}
        </div>
      ))}
    </div>
  );
}
