import React from 'react';
import { Link } from 'react-router-dom';

const Sidebar = () => {
    return (
        <div className="w-64 p-4 text-white bg-gray-800">
            <h2 className="mb-4 text-2xl font-bold">Governance Hub</h2>
            <nav>
                <ul>
                    <li className="mb-2">
                        <Link to="/" className="block p-2 rounded hover:bg-gray-700">Dashboard</Link>
                    </li>
                    <li className="mb-2">
                        <Link to="/system-inventory" className="block p-2 rounded hover:bg-gray-700">System Inventory</Link>
                    </li>
                    <li className="mb-2">
                        <Link to="/ad-users" className="block p-2 rounded hover:bg-gray-700">AD Users</Link>
                    </li>
                    <li className="mb-2">
                        <Link to="/azure-resources" className="block p-2 rounded hover:bg-gray-700">Azure Resources</Link>
                    </li>
                    <li className="mb-2">
                        <Link to="/applications" className="block p-2 rounded hover:bg-gray-700">Applications</Link>
                    </li>
                </ul>
            </nav>
        </div>
    );
};

export default Sidebar;
