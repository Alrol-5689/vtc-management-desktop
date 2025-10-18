package com.vtc.persistence.dao;

import java.util.List;

import com.vtc.model.payslip.Payslip;

public interface PayslipDao extends GenericDao<Payslip, Long> {
	
	List<Payslip> findByDriverAndCompany(Long driverId, Long companyId);

}
