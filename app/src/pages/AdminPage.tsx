import React from 'react';

export const AdminPage: React.FC = () => {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="max-w-2xl mx-auto text-center">
        <h1 className="text-3xl font-bold text-gray-800 mb-4">
          Admin Panel
        </h1>
        <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-6">
          <strong>Internal Access Only:</strong> This admin panel is only accessible from internal networks.
        </div>
        <p className="text-gray-600 mb-8">
          This page demonstrates access control implementation. 
          External requests to /admin are blocked by NGINX.
        </p>
        <div className="bg-white rounded-lg shadow-md p-6">
          <h2 className="text-xl font-semibold mb-4">Admin Features</h2>
          <ul className="text-left space-y-2">
            <li>• Product management</li>
            <li>• Affiliate tracking</li>
            <li>• Commission reports</li>
            <li>• User management</li>
          </ul>
        </div>
      </div>
    </div>
  );
};
