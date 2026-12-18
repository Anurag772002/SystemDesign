import React from 'react'

const UIRender = ({user}) => {
  return (
        <div>
            <div>{user.name}</div>
            <div>{user.email}</div>
        </div>
  )
}

export default UIRender