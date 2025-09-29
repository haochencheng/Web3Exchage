package com.web3.exchange.common.mybatis;

import com.web3.exchange.common.BaseEnum;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import java.sql.*;

public class EnumTypeHandler<E extends Enum<E> & BaseEnum> extends BaseTypeHandler<E> {

    public EnumTypeHandler() {

    }

    private Class<E> type = null;

    public EnumTypeHandler(Class<E> type) {
        if (type == null) throw new IllegalArgumentException("Type argument cannot be null");
        this.type = type;
    }

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, E parameter, JdbcType jdbcType) throws SQLException {
        ps.setInt(i, parameter.getKey());
    }

    @Override
    public E getNullableResult(ResultSet rs, String columnName) throws SQLException {
        int key = rs.getInt(columnName);
        return fromKey(key);
    }

    @Override
    public E getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        int key = rs.getInt(columnIndex);
        return fromKey(key);
    }

    @Override
    public E getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        int key = cs.getInt(columnIndex);
        return fromKey(key);
    }

    private E fromKey(int key) {
        for (E e : type.getEnumConstants()) {
            if (e.getKey() == key) return e;
        }
        return null;
    }
}
