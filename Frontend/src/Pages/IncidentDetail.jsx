import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';

export default function IncidentDetail() {

  const { id } = useParams();
  const [incident, setIncident] = useState(null);
  const [newStatus, setNewStatus] = useState('');

  useEffect(() => {
    fetchIncident();
  }, []);

  const fetchIncident = async () => {
    const response = await axios.get(
      `http://localhost:8080/api/incidents/${id}`
    );
    setIncident(response.data);
    setNewStatus(response.data.status);
  };

  const updateStatus = async () => {
    await axios.patch(
      `http://localhost:8080/api/incidents/${id}`,
      { status: newStatus }
    );
    fetchIncident();
  };

  if (!incident) return <div>Loading...</div>;

  return (
    <div>
      <h2>{incident.title}</h2>
      <p>Service: {incident.service}</p>
      <p>Severity: {incident.severity}</p>

      <p>Status: {incident.status}</p>

      <select
        value={newStatus}
        onChange={(e) => setNewStatus(e.target.value)}
      >
        <option value="OPEN">OPEN</option>
        <option value="IN_PROGRESS">IN_PROGRESS</option>
        <option value="RESOLVED">RESOLVED</option>
      </select>

      <button onClick={updateStatus} style={{ marginLeft: '10px' }}>
        Update Status
      </button>

      <p>Owner: {incident.owner}</p>
      <p>Summary: {incident.summary}</p>
    </div>
  );
}
