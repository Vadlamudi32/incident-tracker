import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/incidents';

export const fetchIncidents = async (
    page = 0,
    size = 10,
    search = '',
    sort = 'createdAt',
    direction = 'desc',
    severity = '',
    service = ''
) => {
    const response = await axios.get(API_BASE_URL + '/all', {
        params: {
            page,
            size,
            search,
            sort,
            direction,
            severity,
            service
        }
    });

    return response.data;
};
