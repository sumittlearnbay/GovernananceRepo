import React, { useState, useEffect } from 'react';
import axios from 'axios';

const ADUsers = () => {
    const [users, setUsers] = useState([]);

    useEffect(() => {
        const fetchUsers = async () => {
            try {
                const response = await axios.get('/api/ad-users', {
                    headers: { Authorization: `Bearer ${localStorage.getItem('token')}` },
                });
                setUsers(response.data);
            } catch (error) {
                console.error('Failed to fetch AD users', error);
            }
        };
        fetchUsers();
    }, []);

    return (
        <div className="p-4 bg-white rounded-lg shadow-md">
            <h2 className="mb-4 text-xl font-bold">Active Directory Users</h2>
            <div className="overflow-x-auto">
                <table className="min-w-full bg-white">
                    <thead>
                        <tr>
                            <th className="px-4 py-2 border">Username</th>
                            <th className="px-4 py-2 border">Group Membership</th>
                            <th className="px-4 py-2 border">Last Login</th>
                            <th className="px-4 py-2 border">Disabled</th>
                        </tr>
                    </thead>
                    <tbody>
                        {users.map((user) => (
                            <tr key={user.id}>
                                <td className="px-4 py-2 border">{user.username}</td>
                                <td className="px-4 py-2 border">{user.groupMembership}</td>
                                <td className="px-4 py-2 border">{new Date(user.lastLogin).toLocaleString()}</td>
                                <td className="px-4 py-2 border">{user.disabled ? 'Yes' : 'No'}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default ADUsers;
