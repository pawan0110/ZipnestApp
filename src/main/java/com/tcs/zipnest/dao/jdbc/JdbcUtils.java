package com.tcs.zipnest.dao.jdbc;

import java.sql.ResultSet;
import java.sql.SQLException;

/** Small type conversions shared by the DAOs. */
final class JdbcUtils {
    private JdbcUtils() {}

    static String name(Enum<?> value) {
        return value == null ? null : value.name();
    }

    static <E extends Enum<E>> E toEnum(Class<E> type, String value) {
        return value == null ? null : Enum.valueOf(type, value);
    }

    static Short toShort(ResultSet rs, String column) throws SQLException {
        short value = rs.getShort(column);
        return rs.wasNull() ? null : value;
    }
}
