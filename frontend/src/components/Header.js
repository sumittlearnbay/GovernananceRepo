import React from 'react';

const Header = () => {
    return (
        <header className="flex items-center justify-between p-4 bg-white shadow-md">
            <h1 className="text-xl font-bold">Dashboard</h1>
            <div>
                {/* User profile, notifications, etc. */}
            </div>
        </header>
    );
};

export default Header;
