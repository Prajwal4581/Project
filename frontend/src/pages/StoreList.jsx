function StoreList() {

  const stores = [
    {
      id: 1,
      name: "DMart",
      address: "Pune",
      rating: 4.5
    },
    {
      id: 2,
      name: "Reliance Fresh",
      address: "Mumbai",
      rating: 4.2
    }
  ];

  return (
    <div>
      <h1>Stores</h1>

      {stores.map(store => (
        <div key={store.id}>
          <h3>{store.name}</h3>
          <p>{store.address}</p>
          <p>Rating: {store.rating}</p>

          <button>Rate Store</button>

          <hr />
        </div>
      ))}
    </div>
  );
}

export default StoreList;