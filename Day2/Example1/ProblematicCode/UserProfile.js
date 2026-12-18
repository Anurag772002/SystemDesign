import React, { useState, useEffect } from 'react';
import axios from 'axios';
// Is there any issue with this code ????

//This code is a React Component
/**
 * This Function too many things and this violates the Single Responsibilty Principle
 * This code is Not Maintainable and Extendable
 */
function UserProfile() {
    /**
     * This Holds the State
     */
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');

    /**
     * This Is Reponsible for Api Calling
     * 
     */
    useEffect(() => {
        setLoading(true);
        axios.get('/api/user/123')
            .then(response => setUser(response.data))
            .catch(error => setError('Error fetching user data'))
            .finally(() => setLoading(false));
    }, []);

    if (loading) return <div>Loading...</div>;
    if (error) return <div>{error}</div>;

    /**
     * This Section is Responsible for Show UI or UI will Look like
     */
    return (
        <div>
            <h1>User Profile</h1>
            {user && (
                <div>
                    <p>Name: {user.name}</p>
                    <p>Email: {user.email}</p>
                    {/* More user details */}
                </div>
            )}
            {/* Additional unrelated UI elements */}
        </div>
    );
}