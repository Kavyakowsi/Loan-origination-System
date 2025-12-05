import React from 'react';
import ApplicantForm from './components/ApplicantForm';
import LoanProductForm from './components/LoanProductForm';
import LoanApplicationForm from './components/LoanApplicationForm';
import ApplicationList from './components/ApplicationList';

function App() {
  return (
    <div style={{ padding: 20 }}>
      <h1>Loan Origination System</h1>
      <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 20 }}>
        <div>
          <ApplicantForm />
          <LoanProductForm />
        </div>
        <div>
          <LoanApplicationForm />
          <ApplicationList />
        </div>
      </div>
    </div>
  );
}

export default App;
