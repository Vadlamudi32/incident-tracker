import { useEffect, useState } from 'react';
import { fetchIncidents } from '../api/incidentApi';
import { useNavigate } from 'react-router-dom';


export default function IncidentList() {

    const [incidents, setIncidents] = useState([]);
    const [pageData, setPageData] = useState(null);
    const [page, setPage] = useState(0);
    const [search, setSearch] = useState('');
    const [sortField, setSortField] = useState('createdAt');
    const [direction, setDirection] = useState('desc');
    const [severity, setSeverity] = useState('');
    const [serviceFilter, setServiceFilter] = useState('');
    const navigate = useNavigate();

    useEffect(() => {
        loadIncidents();
    }, [page, search,sortField, direction, severity,serviceFilter]);

    const loadIncidents = async () => {
    try {
        const data = await fetchIncidents(
            page,
            10,
            search,
            sortField,
            direction,
            severity,
            serviceFilter
        );
        setIncidents(data.content);
        setPageData(data);
    } catch (error) {
        console.error('Error fetching incidents:', error);
    }
};
    const handleSort = (field) => {
        if (sortField === field) {
            setDirection(direction === 'asc' ? 'desc' : 'asc');
        } else {
            setSortField(field);
            setDirection('asc');
        }
    };

    return (
        <div>
            <h1>Incident List</h1>

            <input
                type="text"
                placeholder="Search by title or summary..."
                value={search}
                onChange={(e) => {
                    setPage(0);
                    setSearch(e.target.value);
                }}
            />
             <select
                value={severity}
                onChange={(e) => {
                    setPage(0);
                    setSeverity(e.target.value);
                }}
                style={{ marginLeft: '10px' }}
                >
                <option value="">All Severities</option>
                <option value="SEV1">SEV1</option>
                <option value="SEV2">SEV2</option>
                <option value="SEV3">SEV3</option>
                <option value="SEV4">SEV4</option>
            </select>
            <select
                value={serviceFilter}
                onChange={(e) => {
                    setPage(0);
                    setServiceFilter(e.target.value);
                }}
                style={{ marginLeft: '10px' }}
                >
                <option value="">All Services</option>
                <option value="Service 0">Service 0</option>
                <option value="Service 1">Service 1</option>
                <option value="Service 2">Service 2</option>
                <option value="Service 3">Service 3</option>
                <option value="Service 4">Service 4</option>
            </select>

            <br /><br />
            <button onClick={() => navigate('/create')}>
                Create New Incident
            </button>
            <br /><br />
            <table border="1" cellPadding="5">
                <thead>
                    <tr>
                    <th onClick={() => handleSort('title')}>Title</th>
                    <th onClick={() => handleSort('service')}>Service</th>
                    <th onClick={() => handleSort('severity')}>Severity</th>
                    <th onClick={() => handleSort('status')}>Status</th>
                    </tr>
                </thead>

                    <tbody>
                        {incidents.map((incident) => (
                        <tr
                            key={incident.id}
                            onClick={() => navigate(`/incidents/${incident.id}`)}
                            style={{ cursor: 'pointer' }}
                        >
                            <td>{incident.title}</td>
                            <td>{incident.service}</td>
                            <td>{incident.severity}</td>
                            <td>{incident.status}</td>
                        </tr>
                        ))}
                    </tbody>
            </table>


            <br />

            <button 
                onClick={() => setPage(page - 1)} 
                disabled={page === 0}
            >
                Previous
            </button>

            <span style={{ margin: '0 10px' }}>
                Page {page + 1}
            </span>

            <button 
                onClick={() => setPage(page + 1)} 
                disabled={pageData && page >= pageData.totalPages - 1}
            >
                Next
            </button>
        </div>
    );
}
