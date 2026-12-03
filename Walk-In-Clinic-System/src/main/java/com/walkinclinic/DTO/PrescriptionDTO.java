package com.walkinclinic.DTO;

public class PrescriptionDTO {
	
	private Integer id_prescription;
	private Integer id_visit;
    private String drug_name;
    private String dosage;
    private String frequency;
    private String duration;
    private String notes;
	public Integer getId_prescription() {
		return id_prescription;
	}
	public void setId_prescription(Integer id_prescription) {
		this.id_prescription = id_prescription;
	}
	public Integer getId_visit() {
		return id_visit;
	}
	public void setId_visit(Integer id_visit) {
		this.id_visit = id_visit;
	}
	public String getDrug_name() {
		return drug_name;
	}
	public void setDrug_name(String drug_name) {
		this.drug_name = drug_name;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	private PrescriptionDTO(Integer id_prescription, Integer id_visit, String drug_name, String dosage,
			String frequency, String duration, String notes) {
		super();
		this.id_prescription = id_prescription;
		this.id_visit = id_visit;
		this.drug_name = drug_name;
		this.dosage = dosage;
		this.frequency = frequency;
		this.duration = duration;
		this.notes = notes;
	}
    
    
}
