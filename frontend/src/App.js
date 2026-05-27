import React from 'react';
import { BrowserRouter as Router, Route, Routes } from 'react-router-dom';
import Dashboard from './components/Dashboard';
import Login from './components/Login';
import Layout from './components/Layout';
import SystemInventory from './components/SystemInventory';
import ADUsers from './components/ADUsers';
import AzureResources from './components/AzureResources';
import Applications from './components/Applications';

function App() {
    return (
        <Router>
            <Routes>
                <Route path="/login" element={<Login />} />
                <Route path="/" element={<Layout />}>
                    <Route index element={<Dashboard />} />
                    <Route path="system-inventory" element={<SystemInventory />} />
                    <Route path="ad-users" element={<ADUsers />} />
                    <Route path="azure-resources" element={<AzureResources />} />
                    <Route path="applications" element={<Applications />} />
                </Route>
            </Routes>
        </Router>
    );
}

export default App;
