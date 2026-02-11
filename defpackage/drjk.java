package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drjk extends evor {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        if (r5 > 6) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri a(int i, Uri uri) {
        boolean z;
        int i2 = drjj.a;
        evow evowVar = new evow();
        Integer numValueOf = Integer.valueOf(i);
        evot evotVar = evot.SIZE;
        evowVar.b(evotVar, numValueOf);
        evowVar.a(evotVar);
        try {
            drjh drjhVar = new drjh(uri);
            ejwl.b(true, "options is null");
            ejwl.b(true, "url is null");
            if (drjhVar.a() == null) {
                throw new evop("url path is null");
            }
            List listE = evor.e(drjhVar);
            if (!listE.isEmpty() && "u".equals(listE.get(0))) {
                listE.remove(1);
                listE.remove(0);
            } else if (!listE.isEmpty() && "image".equals(listE.get(0))) {
                listE.remove(0);
            }
            if (listE.size() == 2) {
                listE.remove(0);
            }
            int size = listE.size();
            if (size >= 4) {
                if (size == 4) {
                    if (!((String) listE.get(3)).isEmpty()) {
                        ejwl.b(true, "options is null");
                        ejwl.b(true, "url is null");
                        ejwl.b(drjhVar.a() != null, "url path is null");
                        List listE2 = evor.e(drjhVar);
                        if (listE2.isEmpty() || !((String) listE2.get(0)).equals("image")) {
                            z = false;
                        } else {
                            listE2.remove(0);
                            z = true;
                        }
                        String strA = evov.a(evowVar);
                        if (listE2.size() == 4) {
                            listE2.add("");
                        } else if (listE2.size() == 5) {
                            listE2.add(4, "");
                        }
                        String strC = evor.c((String) listE2.get(4), strA, true);
                        listE2.set(4, strC);
                        if (strC.isEmpty() && listE2.size() > 5) {
                            listE2.remove(4);
                        }
                        if (z) {
                            listE2.add(0, "image");
                        }
                        return drjhVar.b("/".concat(evor.b.b(listE2))).a;
                    }
                }
            }
            int size2 = listE.size();
            if (size2 <= 0 || size2 > 1 || ((String) listE.get(0)).isEmpty()) {
                throw new evop(drjhVar.toString());
            }
            ejwl.b(true, "options is null");
            ejwl.b(true, "url is null");
            ejwl.b(drjhVar.a() != null, "url path is null");
            ejxk ejxkVar = evor.a;
            ArrayList arrayListA = ekjz.a(ejxkVar.g(drjhVar.a()));
            String strA2 = evov.a(evowVar);
            ArrayList arrayListA2 = ekjz.a(ejxkVar.g(drjhVar.a()));
            String strC2 = evor.c(arrayListA2.size() == 2 ? (String) arrayListA2.get(1) : "", strA2, true);
            String strG = (String) arrayListA.get(0);
            if (!strC2.isEmpty()) {
                strG = evor.c.g(strG, strC2, new Object[0]);
            }
            return drjhVar.b(strG).a;
        } catch (evop e) {
            throw new drji(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(Uri uri) {
        drjh drjhVar = new drjh(uri);
        ejwl.a(true);
        String string = drjhVar.toString();
        Pattern pattern = evoy.a;
        if (string != null) {
            return evoy.a.matcher(string).find();
        }
        throw new IllegalArgumentException();
    }
}
