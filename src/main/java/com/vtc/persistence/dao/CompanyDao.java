package com.vtc.persistence.dao;

import java.util.List;

import com.vtc.model.company.Company;

public interface CompanyDao extends GenericDao<Company, Long> {
	
	List<Company> findByDriverId(Long driverId);

}
