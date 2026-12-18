import React from 'react'
import { DataFetcher } from './DataFetcher'
import UIRender from './UIRender';

const Management = () => {
    const {user,loading,error} = DataFetcher(123)

    if (loading) return <div>Loading...</div>;
    if (error) return <div>{error}</div>;


    return user ? <UIRender user={user}></UIRender> : <div>No User Data</div>
}
