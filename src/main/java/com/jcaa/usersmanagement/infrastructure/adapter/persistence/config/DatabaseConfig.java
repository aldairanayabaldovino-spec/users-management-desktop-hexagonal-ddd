
package com.jcaa.usersmanagement.infrastructure.adapter.persistence.config;

public record DatabaseConfig(
        String host,
        int port,
        String databaseName,
        String username,
        String password,
        boolean useSsl) {

    public DatabaseConfig(
            final String host,
            final int port,
            final String databaseName,
            final String username,
            final String password) {
        this(host, port, databaseName, username, password, false);
    }

    public String buildJdbcUrl() {
        final String baseUrl = String.format(
                "jdbc:mysql://%s:%d/%s",
                host,
                port,
                databaseName
        );

        if (useSsl) {
            return baseUrl
                    + "?sslMode=VERIFY_IDENTITY&serverTimezone=UTC";
        }

        return baseUrl
                + "?sslMode=DISABLED&serverTimezone=UTC";
    }
}
