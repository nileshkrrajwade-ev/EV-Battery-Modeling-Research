<div align="center">

# Battery Thermal Management, Electrochemical Modeling & ML Characterization
### M.Tech Research Portfolio (MTP) — Centre for Automotive Research and Tribology (CART), IIT Delhi

[![Institution](https://img.shields.io/badge/IIT%20Delhi-CART%20(2025CTE2572)-B31B1B?style=flat-square)](https://cart.iitd.ac.in/)
[![MTP Status](https://img.shields.io/badge/MTP%20Progress-50%25%20(Phase%201%20Complete)-2ea44f?style=flat-square)](#mtech-project-mtp-roadmap)
[![COMSOL](https://img.shields.io/badge/COMSOL%20Multiphysics-6.3%20(CHT%20%26%20CFD)-005596?style=flat-square)](#repository-overview)
[![Python & ML](https://img.shields.io/badge/Python-ML%20%26%20Data%20Modeling-3776AB?style=flat-square)](#technical-skills--research-capabilities)

**Nilesh Kumar Rajwade** | M.Tech Scholar (`2025CTE2572`)  
*Focus Areas: Battery Thermal Management Systems (BTMS), Conjugate Heat Transfer, Li-ion Cell Characterization (NMC/NCA), Data-Driven State Estimation, and Hybrid Powertrain Analysis*

</div>

---

## Technical Skills & Research Capabilities

| Domain | Tools, Methods & Hands-On Experience |
| :--- | :--- |
| **Multiphysics & CFD Simulation** | **COMSOL Multiphysics 6.3**, 3D Conjugate Heat Transfer (CHT), thermal runaway/hotspot mitigation, and airflow/cooling optimization for **3×3 18650 Li-ion battery modules** |
| **Simulation Automation** | **COMSOL Java API scripting** for automated parametric sweeps, batch post-processing, and large-scale CSV thermal dataset generation |
| **Machine Learning & Data Science** | **Python**, feature engineering, regression/predictive modeling for battery state estimation, and surrogate thermal/electrical behavior modeling |
| **Electrochemical & Thermal Testing** | Experimental & analytical **C-rate thermal response** profiling across **NMC and NCA chemistries**, **OCV–SOC** curve extraction, and **hybrid powertrain characterization** |
| **Technical Documentation** | Research paper authoring, parametric study reporting, and structured M.Tech thesis documentation |

---

## Repository Overview

| Module | Research Focus & Key Deliverables | Status |
| :--- | :--- | :---: |
| **[`01-comsol-simulations`](./01-comsol-simulations)** | **3D CHT & CFD BTMS Modeling:** Thermal simulation of a 3×3 18650 Li-ion module in COMSOL 6.3, automated parametric sweep Java scripts, CSV datasets, plots, and conference paper drafts | `Completed` |
| **[`02-ml-battery-modeling`](./02-ml-battery-modeling)** | **Data-Driven Battery Modeling:** Machine learning pipelines and predictive characterization report (`final_report_submit.pdf`) | `Completed` |
| **[`03-c-rate-thermal-response`](./03-c-rate-thermal-response)** | **Chemistry-Wise Thermal Analysis:** Experimental and analytical evaluation of C-rate effects on surface temperature rise for **NMC & NCA** cells (`ESL7673_shared.pdf` & notes) | `Completed` |
| **[`04-ocv-soc-characterization`](./04-ocv-soc-characterization)** | **Electrochemical Profiling:** Open-Circuit Voltage (OCV) vs. State-of-Charge (SOC) characterization report and curve analysis | `Completed` |
| **[`05-hybrid-characterization`](./05-hybrid-characterization)** | **Hybrid Powertrain & Cell Analysis:** Comparative experimental and simulation-based hybrid characterization study (`CTP-7002`) | `Completed` |
| **[`06-thesis`](./06-thesis)** | **M.Tech Project (MTP) Thesis:** Structured into [`phase-1-midterm-report`](./06-thesis/phase-1-midterm-report) (submitted) and [`phase-2-final-thesis`](./06-thesis/phase-2-final-thesis) (ongoing) | `50% Done` |
| **[`07-publications`](./07-publications)** | **Research Publications:** Published research papers and archived manuscripts | `Completed` |

> **Note:** Large COMSOL binary files (`*.mph` > 50 MB, including `01-comsol-simulations/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph` at 172 MB) are excluded via `.gitignore` to comply with GitHub's 100 MB file limit.

---

## M.Tech Project (MTP) Roadmap

My MTP integrates high-fidelity **3D multiphysics thermal modeling** with **experimental characterization and machine learning** to improve thermal safety and performance prediction in Li-ion battery packs.

### Phase 1 — Completed (50%)
- [x] Literature review on Li-ion BTMS cooling strategies, C-rate heat generation, and data-driven battery modeling
- [x] Development of 3D CHT/CFD model for a 3×3 18650 battery module in COMSOL 6.3
- [x] Automated parametric sweeps via Java scripting and extraction of thermal performance datasets
- [x] Experimental C-rate thermal response (NMC vs. NCA) and OCV–SOC characterization
- [x] Compilation and submission of **MTP Phase 1 / Mid-Term Report** ([`06-thesis/phase-1-midterm-report`](./06-thesis/phase-1-midterm-report))

### Phase 2 — In Progress (Remaining 50%)
- [ ] Coupled electro-thermal validation and extended parametric optimization
- [ ] ML surrogate model training & benchmarking on COMSOL + experimental datasets
- [ ] Final MTP thesis compilation, results synthesis, and defense ([`06-thesis/phase-2-final-thesis`](./06-thesis/phase-2-final-thesis))

---

## Publications (`07-publications`)

1. [Estimation of CO2 Saving From Household.pdf](./07-publications/Estimation%20of%20CO2%20Saving%20From%20Household.pdf)
2. [IJESIT201406_16 Increasing Pollution in Raipur Mechanization and Urbanization.pdf](./07-publications/IJESIT201406_16%20Increasing%20Pollution%20in%20Raipur%20Mechanization%20and%20Urbanization.pdf)
3. [Study of a4-Stroke S.I. Engine Performance.pdf](./07-publications/Study%20of%20a4-Stroke%20S.I.%20Engine%20Performance.pdf)

*(Additional COMSOL conference manuscripts are available under [`01-comsol-simulations`](./01-comsol-simulations).)*

---

## How to Navigate This Repository
* **Looking for simulation workflows & automation?** Check [`01-comsol-simulations`](./01-comsol-simulations) for COMSOL 6.3 modeling reports, Java sweep scripts, and result figures.
* **Looking for experimental & ML reports?** Browse folders `02` through `05` for PDF technical reports and datasets.
* **Looking for MTP progress?** Open [`06-thesis/phase-1-midterm-report`](./06-thesis/phase-1-midterm-report) for the completed half-report.
* **Looking for published papers?** Open [`07-publications`](./07-publications) for archived publications.
