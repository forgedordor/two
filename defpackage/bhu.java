package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bhu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bhr a(bhr... bhrVarArr) {
        List listAsList = Arrays.asList(bhrVarArr);
        return listAsList.isEmpty() ? new bht() : listAsList.size() == 1 ? (bhr) listAsList.get(0) : new bhs(listAsList);
    }
}
