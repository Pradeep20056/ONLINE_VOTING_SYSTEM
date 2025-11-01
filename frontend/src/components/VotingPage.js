import React, { useState, useEffect } from 'react';
import api from '../services/api'; // Import our configured axios instance

function VotingPage() {
  const [candidates, setCandidates] = useState([]);

  // useEffect runs when the component loads
  useEffect(() => {
    // Define an async function to fetch data
    const fetchCandidates = async () => {
      try {
        const response = await api.get('/candidates');
        setCandidates(response.data);
      } catch (error) {
        console.error('Error fetching candidates:', error);
      }
    };

    fetchCandidates();
  }, []); // The empty array [] means this effect runs only once

  return (
    <div>
      <h2>Candidates</h2>
      <ul>
        {candidates.map((candidate) => (
          <li key={candidate.id}>
            {candidate.name} - {candidate.voteCount} votes
          </li>
        ))}
      </ul>
    </div>
  );
}

export default VotingPage;