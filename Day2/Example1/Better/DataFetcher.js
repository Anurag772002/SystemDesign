import React, { useState } from 'react'

export const DataFetcher = (userId) => {
    const [data,setData] = useState({user:null,loading:true,error:""})

    useEffect(() => {
            setLoading(true);
            axios.get('/api/user/123')
                .then(response => setData({...data,response,user}))
                .catch(error => setError({...data,error:'Error fetching user data'}))
                .finally(() => setLoading({...data,loading:false}));
        }, [userId]);
    
    return data;
}