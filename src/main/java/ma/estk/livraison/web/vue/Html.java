package ma.estk.livraison.web.vue;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class Html {

    private Html() {
    }

    public static String esc(Object valeur) {

        if (valeur == null) {
            return "";
        }

        String s = valeur.toString();
        StringBuilder sb = new StringBuilder(s.length() + 16);

        for (char c : s.toCharArray()) {

            switch (c) {

                case '<':
                    sb.append("&lt;");
                    break;

                case '>':
                    sb.append("&gt;");
                    break;

                case '&':
                    sb.append("&amp;");
                    break;

                case '"':
                    sb.append("&#34;");
                    break;

                case '\'':
                    sb.append("&#39;");
                    break;

                default:
                    sb.append(c);
            }
        }

        return sb.toString();
    }

    public static String enc(Object valeur) {

        return valeur == null ? ""
                : URLEncoder.encode(
                        valeur.toString(), StandardCharsets.UTF_8);
    }
}