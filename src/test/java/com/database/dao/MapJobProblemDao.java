package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.MapJobProblemDBModel;

import io.qameta.allure.Step;

public class MapJobProblemDao {
	
	private static final Logger LOGGER = LogManager.getLogger(MapJobProblemDao.class);

	private static final String PROBLEM_QUERY = """
			Select * from map_job_problem where tr_job_head_id=?
			""";

	private MapJobProblemDao() {

	}

	@Step("Retrieving the problem details info from the database for specific Job head ID")
	public static MapJobProblemDBModel getProblemDetails(int tr_job_head_id) {
		Connection conn;
		MapJobProblemDBModel mapJobProblemDBModel = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DatabaseManager.getConnection();
			ps = conn.prepareStatement(PROBLEM_QUERY);
			ps.setInt(1, tr_job_head_id);
			rs = ps.executeQuery();
			while (rs.next()) {
				mapJobProblemDBModel = new MapJobProblemDBModel(rs.getInt("id"), rs.getInt("tr_job_head_id"),
						rs.getInt("mst_problem_id"), rs.getString("remark"));
			}

		} catch (SQLException e) {
			LOGGER.error("Cannot convert the result set to the mapJobProblemDBModel bean",e);
			e.printStackTrace();
		}
		return mapJobProblemDBModel;
	}
}