const express = require('express');
const app = express();
const port = 3000;
const db = require('./db');

app.use(express.json());

let dataStore = [];
let currentId = 1;

// app.get('/api/data', (req, res) => {
//     res.json({
//         // message: 'Hello from API',
//         message: 'Success',
//         data: dataStore
//     });
// });

// app.post('/api/data', (req, res) => {
//     const { name, age, gender, job } = req.body;

//     if (!name || !age || !gender || !job) {
//         return res.status(400).json({error: 'All field are required'});
//     }

//     const newPerson = {
//         id: currentId++,
//         name,
//         age,
//         gender,
//         job
//     };

//     dataStore.push(newPerson);
    
//     // res.json({ message: `Data received: ${name}` });

//     res.json({
//         message: "Person added",
//         data: dataStore
//     });
// });

// app.put('/api/data/:id', (req, res) => {
//     const id = parseInt(req.params.id);
//     const { name, age, gender, job } = req.body;

//     const index = dataStore.findIndex(p => p.id === id);
//     if (index === -1) {
//         return res.status(404).json({ message: "Person not found" });
//     }

//     dataStore[index] = {
//         id,
//         name,
//         age,
//         gender,
//         job
//     };

//     res.json({
//         message: "Person updated",
//         data: dataStore
//     });
// });

// app.delete('/api/data/:id', (req, res) => {
//     const id = parseInt(req.params.id);

//     dataStore = dataStore.filter(p => p.id !== id);

//     res.json({
//         message: "Person deleted",
//         data: dataStore
//     });
// });



// TUGAS MODUL 8

app.get('/api/data', (req, res) => {
    db.query("SELECT * FROM persons", (err, result) => {
        if (err) return res.status(500).json({ message: err });
        res.json({ message: "Success", data: result });
    });
});

app.post('/api/data', (req, res) => {
    const { name, age, gender, job } = req.body;

    const sql = "INSERT INTO persons (name, age, gender, job) VALUES (?, ?, ?, ?)";
    db.query(sql, [name, age, gender, job], (err) => {
        if (err) return res.status(500).json({ message: err });
        res.json({ message: "Person added" });
    });
});

app.put('/api/data/:id', (req, res) => {
    const { name, age, gender, job } = req.body;
    const id = req.params.id;

    const sql = "UPDATE persons SET name=?, age=?, gender=?, job=? WHERE id=?";
    db.query(sql, [name, age, gender, job, id], (err) => {
        if (err) return res.status(500).json({ message: err });
        res.json({ message: "Person updated" });
    });
});

app.delete('/api/data/:id', (req, res) => {
    const id = req.params.id;

    db.query("DELETE FROM persons WHERE id=?", [id], (err) => {
        if (err) return res.status(500).json({ message: err });
        res.json({ message: "Person deleted" });
    });
});

app.listen(port, () => {
    console.log(`Server running at http://localhost:${port}`);
});