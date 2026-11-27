package ma.estk.livraison.domain;

import java.io.Serializable;

public final class UtilisateurSession implements Serializable {
    private static final long serialVersionUID = 1L;

    private final long id;
    private final String login;
    private final Role role;

    public UtilisateurSession(long id, String login, Role role) {
        this.id = id;
        this.login = login;
        this.role = role;
    }

    public long getId() { return id; }
    public String getLogin() { return login; }
    public Role getRole() { return role; }

    public boolean isAdmin() {
        return role == Role.ADMIN;
    }
}