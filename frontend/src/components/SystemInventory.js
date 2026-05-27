import React, { useState, useEffect } from 'react';
import axios from 'axios';

const SystemInventory = () => {
    const [inventory, setInventory] = useState([]);

    useEffect(() => {
        const fetchInventory = async () => {
            try {
                const response = await axios.get('/api/system-inventory', {
                    headers: { Authorization: `Bearer ${localStorage.getItem('token')}` },
                });
                setInventory(response.data);
            } catch (error) {
                console.error('Failed to fetch system inventory', error);
            }
        };
        fetchInventory();
    }, []);

    return (
        <div className="p-4 bg-white rounded-lg shadow-md">
            <h2 className="mb-4 text-xl font-bold">System Inventory</h2>
            <div className="overflow-x-auto">
                <table className="min-w-full bg-white">
                    <thead>
                        <tr>
                            <th className="px-4 py-2 border">Scan Date</th>
                            <th className="px-4 py-2 border">CPU Usage</th>
                            <th className="px-4 py-2 border">RAM Usage</th>
                        </tr>
                    </thead>
                    <tbody>
                        {inventory.map((item) => (
                            <tr key={item.id}>
                                <td className="px-4 py-2 border">{new Date(item.scanDate).toLocaleString()}</td>
                                <td className="px-4 py-2 border">{item.cpuUsage}</td>
                                <td className="px-4 py-2 border">{item.ramUsage}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default SystemInventory;
