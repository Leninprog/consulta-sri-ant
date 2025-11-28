import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'

function App() {
    const [form, setForm] = useState({
        email: "",
        ruc: "",
        placa: "",
    });

    const [resultado, setResultado] = useState(null);
    const [loading, setLoading] = useState(false);
    const [errorMsg, setErrorMsg] = useState("");

    const handleChange = (e) => {
        const { name, value } = e.target;
        setForm((prev) => ({
            ...prev,
            [name]: value,
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        setErrorMsg("");
        setResultado(null);

        try {
            const params = new URLSearchParams();
            params.append("email", form.email);
            params.append("ruc", form.ruc);
            params.append("placa", form.placa);

            const res = await fetch("http://localhost:8080/api/consulta-completa", {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded",
                },
                body: params.toString(),
            });

            if (!res.ok) {
                throw new Error("Error en la consulta");
            }

            const data = await res.json();
            setResultado(data);
        } catch (err) {
            console.error(err);
            setErrorMsg("Hubo un problema al realizar la consulta.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div
            style={{
                maxWidth: "900px",
                margin: "0 auto",
                padding: "2rem",
                fontFamily: "sans-serif",
            }}
        >
            <h1>Consulta SRI / ANT</h1>
            <p>Ingresa tu correo, RUC/Cédula y placa para consultar.</p>

            <form onSubmit={handleSubmit} style={{ marginBottom: "2rem" }}>
                <div style={{ marginBottom: "1rem" }}>
                    <label>
                        Email:{" "}
                        <input
                            type="email"
                            name="email"
                            value={form.email}
                            onChange={handleChange}
                            required
                            style={{ width: "300px" }}
                        />
                    </label>
                </div>

                <div style={{ marginBottom: "1rem" }}>
                    <label>
                        RUC / Cédula:{" "}
                        <input
                            type="text"
                            name="ruc"
                            value={form.ruc}
                            onChange={handleChange}
                            required
                            style={{ width: "200px" }}
                        />
                    </label>
                </div>

                <div style={{ marginBottom: "1rem" }}>
                    <label>
                        Placa:{" "}
                        <input
                            type="text"
                            name="placa"
                            value={form.placa}
                            onChange={handleChange}
                            required
                            style={{ width: "150px" }}
                        />
                    </label>
                </div>

                <button type="submit" disabled={loading}>
                    {loading ? "Consultando..." : "Consultar"}
                </button>
            </form>

            {errorMsg && <p style={{ color: "red" }}>{errorMsg}</p>}

            {resultado && (
                <div style={{ display: "grid", gap: "1rem" }}>
                    {/* Datos del contribuyente */}
                    <section
                        style={{
                            border: "1px solid #ccc",
                            padding: "1rem",
                            borderRadius: "8px",
                        }}
                    >
                        <h2>Datos del Contribuyente (SRI)</h2>
                        {resultado.contribuyente?.contribuyente ? (
                            <>
                                <p>
                                    <strong>Razón Social:</strong>{" "}
                                    {resultado.contribuyente.razonSocial}
                                </p>
                                <p>
                                    <strong>Estado:</strong>{" "}
                                    {resultado.contribuyente.estadoContribuyenteRuc}
                                </p>
                                <p>
                                    <strong>Actividad Económica:</strong>{" "}
                                    {resultado.contribuyente.actividadEconomicaPrincipal}
                                </p>
                                <p>
                                    <strong>Tipo Contribuyente:</strong>{" "}
                                    {resultado.contribuyente.tipoContribuyente}
                                </p>
                            </>
                        ) : (
                            <p>No es contribuyente registrado en el SRI.</p>
                        )}
                    </section>

                    {/* Datos del vehículo */}
                    <section
                        style={{
                            border: "1px solid #ccc",
                            padding: "1rem",
                            borderRadius: "8px",
                        }}
                    >
                        <h2>Datos del Vehículo</h2>
                        <p>
                            <strong>Placa:</strong> {resultado.vehiculo?.placa}
                        </p>
                        <p>
                            <strong>Marca:</strong> {resultado.vehiculo?.marca}
                        </p>
                        <p>
                            <strong>Modelo:</strong> {resultado.vehiculo?.modelo}
                        </p>
                        <p>
                            <strong>Año:</strong> {resultado.vehiculo?.anio}
                        </p>
                    </section>

                    {/* Puntos de licencia */}
                    <section
                        style={{
                            border: "1px solid #ccc",
                            padding: "1rem",
                            borderRadius: "8px",
                        }}
                    >
                        <h2>Puntos de Licencia (ANT)</h2>
                        <p>
                            <strong>Cédula:</strong> {resultado.puntos?.cedula}
                        </p>
                        <p>
                            <strong>Placa:</strong> {resultado.puntos?.placa}
                        </p>
                        <p>
                            <strong>Puntos:</strong> {resultado.puntos?.puntos}
                        </p>
                        <p>
                            <strong>Última actualización:</strong>{" "}
                            {resultado.puntos?.ultimoUpdate}
                        </p>
                    </section>
                </div>
            )}
        </div>
    );
}

export default App;