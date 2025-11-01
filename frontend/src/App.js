import React from 'react';
import VotingPage from './components/VotingPage';
import './App.css';

function App() {
  return (
    <div className="App">
      <header className="App-header">
        <h1>Online Voting System</h1>
        <VotingPage />
      </header>
    </div>
  );
}

export default App;