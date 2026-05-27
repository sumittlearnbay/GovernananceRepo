import React, { useState, useEffect } from 'react';
import axios from 'axios';

const Applications = () => {
    const [applications, setApplications] = useState([]);

    useEffect(() => {
        const fetchApplications = async () => {
            try {
                const response = await axios.get('/api/applications', {
                    headers: { Authorization: `Bearer ${localStorage.getItem('token')}` },
                });
                setApplications(response.data);
            } catch (error) {
                console.error('Failed to fetch applications', error);
            }
        };
        fetchApplications();
    }, []);

    return (
        <div className="p-4 bg-white rounded-lg shadow-md">
            <h2 className="mb-4 text-xl font-bold">Enterprise Applications</h2>
            <div className="overflow-x-auto">
                <table className="min-w-full bg-white">
                    <thead>
                        <tr>
                            <th className="px-4 py-2 border">Application Name</th>
                            <th className="px-4 py-2 border">Owner</th>
                            <th className="px-4 py-2 border">Environment</th>
                            <th className="px-4 py-2 border">Health Status</th>
                            <th className="px-4 py-2 border">Audit Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        {applications.map((app) => (
                            <tr key={app.id}>
                                <td className="px-4 py-2 border">{app.applicationName}</td>
                                <td className="px-4 py-2 border">{app.owner}</td>
                                <td className="px-4 py-2 border">{app.environment}</td>
                                <td className="px-4 py-2 border">{app.healthStatus}</td>
                                <td className="px-4 py-2 border">{app.auditStatus}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default Applications;
