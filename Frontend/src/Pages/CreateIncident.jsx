import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';

export default function CreateIncident() {

  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    title: '',
    service: '',
    severity: 'SEV1',
    owner: '',
    summary: ''
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    await axios.post(
      'http://localhost:8080/api/incidents/create',
      formData
    );

    navigate('/');
  };

  return (
    <div>
      <h2>Create Incident</h2>

      <form onSubmit={handleSubmit}>

        <div>
          <label>Title:</label>
          <input
            type="text"
            name="title"
            value={formData.title}
            onChange={handleChange}
            required
          />
        </div>

        <div>
          <label>Service:</label>
          <input
            type="text"
            name="service"
            value={formData.service}
            onChange={handleChange}
            required
          />
        </div>

        <div>
          <label>Severity:</label>
          <select
            name="severity"
            value={formData.severity}
            onChange={handleChange}
          >
            <option value="SEV1">SEV1</option>
            <option value="SEV2">SEV2</option>
            <option value="SEV3">SEV3</option>
            <option value="SEV4">SEV4</option>
          </select>
        </div>

        <div>
          <label>Owner:</label>
          <input
            type="text"
            name="owner"
            value={formData.owner}
            onChange={handleChange}
          />
        </div>

        <div>
          <label>Summary:</label>
          <textarea
            name="summary"
            value={formData.summary}
            onChange={handleChange}
          />
        </div>

        <br />

        <button type="submit">Create</button>

      </form>
    </div>
  );
}
