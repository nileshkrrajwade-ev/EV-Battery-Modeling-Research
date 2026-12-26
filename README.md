<div align="center">

# Battery Thermal Management, Electrochemical Modeling & ML Characterization
### M.Tech Research Portfolio (MTP) — Electric Mobility, IIT Delhi

[![Institution](https://img.shields.io/badge/IIT%20Delhi-M.Tech%20Electric%20Mobility%20(2025CTE2572)-B31B1B?style=flat-square)](https://cart.iitd.ac.in/)
[![Portfolio](https://img.shields.io/badge/Portfolio-nileshkrrajwade--ev.github.io-00e5ff?style=flat-square)](https://nileshkrrajwade-ev.github.io/)
[![MTP Status](https://img.shields.io/badge/MTP%20Progress-50%25%20(Phase%201%20Complete)-2ea44f?style=flat-square)](#mtech-project-mtp-roadmap)
[![COMSOL](https://img.shields.io/badge/COMSOL%20Multiphysics-6.3%20(CHT%20%26%20CFD)-005596?style=flat-square)](#repository-overview)
[![Modeling](https://img.shields.io/badge/PyBaMM%20%7C%20Simulink-2--RC%20ECM%20%26%20EIS-F58025?style=flat-square)](#technical-skills--research-capabilities)
[![Python & ML](https://img.shields.io/badge/Python-ML%20%26%20Diagnostics-3776AB?style=flat-square)](#technical-skills--research-capabilities)

**Nilesh Kumar Rajwade** | M.Tech Scholar in Electric Mobility (`2025CTE2572`, IIT Delhi)  
*Focus Areas: Electro-Thermal Modeling • Battery Modeling & Diagnostics • Li-Ion Cell Characterization (NMC / NCA / LFP) • AI/ML for Battery Systems • Battery Safety & High-Voltage Battery Packs • Hybrid Energy Storage Systems • Hydrogen Fuel-Cell*

</div>

---

## About & Research Profile

I am an M.Tech scholar in **Electric Mobility** at the **Indian Institute of Technology (IIT) Delhi** (Centre for Automotive Research and Tribology — CART), specializing in physics-based and data-driven lithium-ion battery engineering. My research integrates **3D multiphysics thermal/CFD modeling**, **equivalent circuit and electrochemical modeling**, **experimental cell characterization (NMC, NCA, LFP)**, and **machine learning diagnostics** to advance battery safety, state estimation, and thermal management.

* **M.Tech Thesis Title:** *An Experimental Characterisation and Temperature-Sensitive Voltage Hysteresis Modelling of Lithium-Ion Batteries*
* **Supervisors:** Prof. Husain Kanchwala & Prof. Saurabh Saxena (IIT Delhi)

---

## Industrial Internship

### Indian Oil Corporation Limited (IOCL), R&D Centre — Faridabad
**Auto Research Department | Industrial Trainee** *(June 2026 – August 2026)*
* **Project:** *Development & Validation of a MATLAB/Simulink 2-RC Equivalent Circuit Model (ECM)* for Li-ion battery pack applications (certified project on NMC battery pack).
* **Core Focus & Learning:** Built and validated a **2-RC Equivalent Circuit Model** workflow in **MATLAB/Simulink**, focusing on dynamic voltage-polarization representation, RC parameter identification methodology, and model-validation pipelines. Technical reports and certificate are archived in [`08-iocl-internship`](./08-iocl-internship) *(raw cell datasets are not included)*.

---

## Technical Skills & Research Capabilities

| Domain | Tools, Methods & Hands-On Experience |
| :--- | :--- |
| **Battery Modeling & Electrochemistry** | **PyBaMM**, **MATLAB/Simulink**, **2-RC Equivalent Circuit Modeling (ECM)**, **Voltage Hysteresis & OCV–SOC Modeling**, **SOC & SOH Estimation**, **Electrochemical Impedance Spectroscopy (EIS)**, Parameter Identification |
| **Multiphysics & CFD Simulation** | **COMSOL Multiphysics 6.3**, 3D Conjugate Heat Transfer (CHT), thermal hotspot mitigation, and airflow/cooling optimization for **3×3 18650 Li-ion battery modules** |
| **Simulation Automation** | **COMSOL Java API scripting** for automated parametric sweeps, batch post-processing, and structured CSV thermal dataset generation |
| **Machine Learning & Data Analysis** | **Python** (`NumPy`, `Pandas`, `Matplotlib`, `Scikit-learn`), **MATLAB**, signal preprocessing, **PCA**, **Random Forest / KNN** fault classification (90% test accuracy), **Deep Learning**, and surrogate modeling |
| **Electrochemical & Thermal Testing** | **C-rate thermal response** profiling (**NMC, NCA, LFP** chemistries, 0.2C–3C), **OCV–SOC** characterization (C/20 & pulse-current at 25°C vs. 45°C), and **hybrid EV powertrain characterization** |
| **CAD & Quality Engineering** | **AutoCAD**, **Creo (Pro/E)**, **SolidWorks**, Root Cause Analysis (5-Why, Fishbone, Pareto), and technical/research publication authoring |

---

## Repository Overview

| Module | Research Focus & Key Deliverables | Status |
| :--- | :--- | :---: |
| **[`01-comsol-simulations`](./01-comsol-simulations)** | **3D CHT & CFD BTMS Modeling:** Thermal simulation of a 3×3 18650 Li-ion module in COMSOL 6.3, automated parametric sweep Java scripts, CSV datasets, plots, and conference paper manuscripts | `Completed` |
| **[`02-ml-battery-modeling`](./02-ml-battery-modeling)** | **ML Fault Diagnosis & Condition Monitoring:** Signal preprocessing, feature extraction, PCA, and Random Forest/KNN classification report (`final_report_submit.pdf`) | `Completed` |
| **[`03-c-rate-thermal-response`](./03-c-rate-thermal-response)** | **Chemistry-Wise C-Rate Thermal Analysis:** Evaluation of C-rate (0.2C–3C) effects on surface temperature rise, heat generation, and capacity fade (`ESL7673_shared.pdf` & notes) | `Completed` |
| **[`04-ocv-soc-characterization`](./04-ocv-soc-characterization)** | **OCV–SOC & Temperature Profiling:** Low-current (C/20) and pulse-current OCV–SOC characterization across 25°C and 45°C (`Battery_Final_Report_submited_by me.pdf`) | `Completed` |
| **[`05-hybrid-characterization`](./05-hybrid-characterization)** | **Hybrid EV Powertrain & Energy Analysis:** Speed–torque performance, BSFC, efficiency mapping, and EV/HEV energy optimization (`CTP-7002`) | `Completed` |
| **[`06-thesis`](./06-thesis)** | **M.Tech Project (MTP) Thesis:** *Voltage Hysteresis & Experimental Characterisation of Li-Ion Batteries* — [`phase-1-midterm-report`](./06-thesis/phase-1-midterm-report) (submitted) & [`phase-2-final-thesis`](./06-thesis/phase-2-final-thesis) (ongoing) | `50% Done` |
| **[`07-publications`](./07-publications)** | **Research Publications:** Peer-reviewed journal papers archived in PDF | `Completed` |
| **[`08-iocl-internship`](./08-iocl-internship)** | **IOCL R&D Industrial Internship:** Development & validation of a 2-RC Equivalent Circuit Model (ECM) in MATLAB/Simulink (`Nilesh_Internship_Report_IOCL.pdf`, `IOCL_Internship_Report_with_TOC.docx`, Certificate) | `Completed` |
| **[`09-work_experience`](./09-work_experience)** | **Industry Work Experience:** Experience certificate from V-Access India Pvt. Ltd. (Engineer, Quality & Engineering Dept., Jan 2021 – Sep 2024) | `Completed` |
| **[`10-Achievements & Conferences`](./10-Achievements%20%26%20Conferences)** | **Achievements, Training & Conferences:** Certificates from SAIL Bhilai Steel Plant (2014, 2016), 102nd Indian Science Congress, IEI National Convention, ICRTSE-2016, JKIE, and Saakshar Bharat | `Completed` |

> **Note:** Large COMSOL binary files (`*.mph` > 50 MB, including `01-comsol-simulations/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph` at 172 MB) are excluded via `.gitignore` to comply with GitHub's 100 MB file limit.

---

## M.Tech Project (MTP) Roadmap

My MTP integrates **experimental battery characterization**, **temperature-sensitive voltage hysteresis modeling**, **3D multiphysics thermal modeling**, and **machine learning** to improve thermal safety and state prediction in Li-ion battery packs.

### Phase 1 — Completed (50%)
- [x] Literature review on Li-ion BTMS cooling strategies, voltage hysteresis, C-rate heat generation, and ML battery modeling
- [x] Development of 3D CHT/CFD model for a 3×3 18650 battery module in COMSOL 6.3
- [x] Automated parametric sweeps via Java scripting and extraction of thermal performance datasets
- [x] Experimental C-rate thermal response (NMC/NCA) and OCV–SOC characterization (C/20 & pulse methods)
- [x] Compilation and submission of **MTP Phase 1 / Mid-Term Report** ([`06-thesis/phase-1-midterm-report`](./06-thesis/phase-1-midterm-report))

### Phase 2 — In Progress (Remaining 50%)
- [ ] Temperature-sensitive voltage hysteresis & parameter identification modeling across operating temperatures
- [ ] Coupled electro-thermal validation and extended parametric optimization
- [ ] ML surrogate model training & benchmarking on simulation + experimental datasets
- [ ] Final MTP thesis compilation, results synthesis, and defense ([`06-thesis/phase-2-final-thesis`](./06-thesis/phase-2-final-thesis))

---

## Publications (`07-publications`)

1. [Study of a 4-Stroke S.I. Engine Performance Using Gasoline & Hydrogen Fuel](./07-publications/Study%20of%20a4-Stroke%20S.I.%20Engine%20Performance.pdf) — *Advance Physics Letter, 2015*
2. [Estimation of CO2 Saving From Household Appliances Assisted With Solar Technology](./07-publications/Estimation%20of%20CO2%20Saving%20From%20Household.pdf) — *Advance Physics Letter, 2015*
3. [Increasing Pollution Status in Raipur City Due To Mechanization and Urbanisation](./07-publications/IJESIT201406_16%20Increasing%20Pollution%20in%20Raipur%20Mechanization%20and%20Urbanization.pdf) — *IJESIT, 2014*

*(Additional COMSOL conference manuscripts are archived under [`01-comsol-simulations`](./01-comsol-simulations).)*

---

## How to Navigate This Repository
* **Looking for simulation workflows & automation?** Check [`01-comsol-simulations`](./01-comsol-simulations) for COMSOL 6.3 modeling reports, Java sweep scripts, and result figures.
* **Looking for experimental & ML reports?** Browse folders `02` through `05` for PDF technical reports and characterization studies.
* **Looking for MTP progress?** Open [`06-thesis/phase-1-midterm-report`](./06-thesis/phase-1-midterm-report) for the completed half-report.
* **Looking for published papers?** Open [`07-publications`](./07-publications) for archived publications.
* **Looking for industrial internship & work experience?** Open [`08-iocl-internship`](./08-iocl-internship) and [`09-work_experience`](./09-work_experience) for reports and experience certificates.
* **Looking for conference & training certificates?** Open [`10-Achievements & Conferences`](./10-Achievements%20%26%20Conferences).
