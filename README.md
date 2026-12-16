# Battery Modeling, Simulation & ML Characterization

![Thesis Progress](https://img.shields.io/badge/Thesis%20Progress-50%25%20(Phase%201%20Complete)-blue)
![Focus](https://img.shields.io/badge/Focus-Electrochemical%20Modeling%20%26%20ML-brightgreen)

Research portfolio repository for **Nilesh Kumar Rajwade** (`2025CTE2572`, Centre for Automotive Research and Tribology, IIT Delhi), consolidating multiphysics Battery Thermal Management System (BTMS) modeling, machine-learning-based battery characterization, electrochemical testing, hybrid powertrain analysis, and M.Tech thesis documentation.

---

## Repository Navigation

| Folder | Description | Status |
| :--- | :--- | :--- |
| [`01-comsol-simulations`](./01-comsol-simulations) | 3D Conjugate Heat Transfer (CHT) & CFD thermal modeling of a $3\times 3$ 18650 Li-ion battery module in COMSOL 6.3, including Java automation scripts, parametric sweep CSVs, figures, technical reports, slides, and conference papers. | Completed |
| [`02-ml-battery-modeling`](./02-ml-battery-modeling) | Machine learning modeling and data-driven battery characterization report (`final_report_submit.pdf`). | Completed |
| [`03-c-rate-thermal-response`](./03-c-rate-thermal-response) | Experimental & analytical evaluation of C-rate effects on surface temperature rise across NMC and NCA chemistries (`ESL7673_shared.pdf`, summary notes). | Completed |
| [`04-ocv-soc-characterization`](./04-ocv-soc-characterization) | Open-Circuit Voltage (OCV) vs. State-of-Charge (SOC) characterization report (`Battery_Final_Report_submited_by me.pdf`). | Completed |
| [`05-hybrid-characterization`](./05-hybrid-characterization) | Hybrid vehicle powertrain characterization and energy analysis (`CTP-7002`). | Completed |
| [`06-thesis`](./06-thesis) | M.Tech Thesis documentation split into [`phase-1-midterm-report`](./06-thesis/phase-1-midterm-report) (submitted Part I report & slides) and [`phase-2-final-thesis`](./06-thesis/phase-2-final-thesis) (ongoing). | 50% Complete |
| [`07-publications`](./07-publications) | Published research papers and archived manuscripts. | Active |

> **Note on Large Binary Files:** Large COMSOL model binaries (`*.mph` > 50 MB, including `01-comsol-simulations/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph` at 172 MB) are excluded via `.gitignore` to comply with GitHub's 100 MB file size limit. All simulation Java scripts, exported CSV datasets, LaTeX sources, figures, and reports are tracked.

---

## Thesis Milestones

### Phase 1: Midterm / Part I (Completed)
- [x] Literature review & problem formulation on Li-ion thermal management and electrochemical-ML modeling
- [x] OCV–SOC characterization and C-rate thermal response analysis (NMC & NCA)
- [x] 3D CHT/CFD modeling, mesh independence study, and parametric sweeps (C-rate, velocity, spacing, HTC) in COMSOL 6.3
- [x] M.Tech Part I End-Term Report (`MTech_Part_I_endterm_Report_2025CTE2572.docx`) and Presentation (`MTP_Part_I_end_term_Final_2025CTE2572.pptx`)

### Phase 2: Final Thesis Compilation & Defense (In Progress)
- [ ] Coupled electrochemical–thermal–ML surrogate modeling integration
- [ ] Experimental validation and extended sensitivity analysis
- [ ] Final M.Tech Thesis manuscript compilation and formatting
- [ ] Final Thesis Defense presentation and viva preparation

---

## Publications (`07-publications`)

Papers currently archived in [`07-publications`](./07-publications):

1. [Estimation of CO2 Saving From Household.pdf](./07-publications/Estimation%20of%20CO2%20Saving%20From%20Household.pdf)
2. [IJESIT201406_16 Increasing Pollution in Raipur Mechanization and Urbanization.pdf](./07-publications/IJESIT201406_16%20Increasing%20Pollution%20in%20Raipur%20Mechanization%20and%20Urbanization.pdf)
3. [Study of a4-Stroke S.I. Engine Performance.pdf](./07-publications/Study%20of%20a4-Stroke%20S.I.%20Engine%20Performance.pdf)

*(Additional COMSOL conference manuscripts are also archived under [`01-comsol-simulations`](./01-comsol-simulations).)*
