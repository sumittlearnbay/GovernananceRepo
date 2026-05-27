import React, { useState, useEffect } from 'react';
import axios from 'axios';

const AzureResources = () => {
    const [resources, setResources] = useState([]);

    useEffect(() => {
        const fetchResources = async () => {
            try {
                const response = await axios.get('/api/azure-resources', {
                    headers: { Authorization: `Bearer ${localStorage.getItem('token')}` },
                });
                setResources(response.data);
            } catch (error) {
                console.error('Failed to fetch Azure resources', error);
            }
        };
        fetchResources();
    }, []);

    return (
        <div className="p-4 bg-white rounded-lg shadow-md">
            <h2 className="mb-4 text-xl font-bold">Azure Resources</h2>
            <div className="overflow-x-auto">
                <table className="min-w-full bg-white">
                    <thead>
                        <tr>
                            <th className="px-4 py-2 border">Resource Name</th>
                            <th className="px-4 py-2 border">Resource Type</th>
                            <th className="px-4 py-2 border">Resource Group</th>
                            <th className="px-4 py-2 border">Subscription</th>
                            <th className="px-4 py-2 border">Cost</th>
                        </tr>
                    </thead>
                    <tbody>
                        {resources.map((resource) => (
                            <tr key={resource.id}>
                                <td className="px-4 py-2 border">{resource.resourceName}</td>
                                <td className="px-4 py-2 border">{resource.resourceType}</td>
                                <td className="px-4 py-2 border">{resource.resourceGroup}</td>
                                <td className="px-4 py-2 border">{resource.subscription}</td>
                                <td className="px-4 py-2 border">${resource.cost.toFixed(2)}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default AzureResources;
