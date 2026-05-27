import React from 'react';
import { Chart as ChartJS, ArcElement, Tooltip, Legend, CategoryScale, LinearScale, BarElement } from 'chart.js';
import { Doughnut, Bar } from 'react-chartjs-2';

ChartJS.register(ArcElement, Tooltip, Legend, CategoryScale, LinearScale, BarElement);

const Dashboard = () => {
    const doughnutData = {
        labels: ['Compliant', 'Needs Review', 'Non-Compliant'],
        datasets: [
            {
                data: [300, 50, 100],
                backgroundColor: ['#4CAF50', '#FFC107', '#F44336'],
            },
        ],
    };

    const barData = {
        labels: ['January', 'February', 'March', 'April', 'May', 'June'],
        datasets: [
            {
                label: 'Audit Findings',
                data: [12, 19, 3, 5, 2, 3],
                backgroundColor: 'rgba(75, 192, 192, 0.6)',
            },
        ],
    };

    return (
        <div>
            <div className="grid grid-cols-1 gap-6 md:grid-cols-2 lg:grid-cols-4">
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Security Posture</h3>
                    <p className="text-2xl font-bold">Good</p>
                </div>
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Inactive Accounts</h3>
                    <p className="text-2xl font-bold">12</p>
                </div>
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Governance Alerts</h3>
                    <p className="text-2xl font-bold">5</p>
                </div>
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Compliance Score</h3>
                    <p className="text-2xl font-bold">85%</p>
                </div>
            </div>
            <div className="grid grid-cols-1 gap-6 mt-6 md:grid-cols-2">
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Compliance Status</h3>
                    <Doughnut data={doughnutData} />
                </div>
                <div className="p-4 bg-white rounded-lg shadow-md">
                    <h3 className="text-lg font-medium">Audit Findings Over Time</h3>
                    <Bar data={barData} />
                </div>
            </div>
        </div>
    );
};

export default Dashboard;
