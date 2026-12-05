/**
 * this component will keep track of the Visitor object/logs in the project
 */

import React, { useState, useEffect } from 'react';
import apiService from "../../services/apiService";
import { Table, Button, Modal, Form } from "react-bootstrap";
import 'bootstrap/dist/css/bootstrap.min.css';

const Visitors = () => {

	const [visitVisible, setVisitVisible] = useState(false);
	const [patientList, setPatientList] = useState([]);
	
	useEffect(() => {
		
		refreshPatientList();
		
	}, []);
	
	// this function is going to retrieve the patient list that will provide the searchable list on the frontend.
	
	const refreshPatientList = async () => {
		
		const resp = await apiService.getPatientRecords();
		
		if (Array.isArray(resp.data)) {
			
			setPatientList(resp.data);
		}
	}

	const handleStartNewVisit = () => {

		setVisitVisible(true);
	}

	return (
		<>
			<p>Search for a registered patient below</p>
			<p>Click the button below to begin a new visit</p>
			<Button onClick={handleStartNewVisit}>Start new visit</Button>

			<Modal show={visitVisible} onHide={setVisitVisible(false)} size="lg">
				<Modal.Header>
					<Modal.Title>Fill needed details for visit below</Modal.Title>
				</Modal.Header>
				<Modal.Body>

				</Modal.Body>
				<Modal.Footer>
					<Button onClick={setVisitVisible(false)}>Cancel</Button>
					<Button onClick={handleNewVisitSubmission}>Start Visit</Button>
				</Modal.Footer>
			</Modal>
		</>

	)


}

export default Visitors;