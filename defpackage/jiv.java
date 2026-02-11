package defpackage;

import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import java.util.Collection;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jiv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final jcr a(jcr jcrVar, fdap fdapVar) {
        for (jcr jcrVarS = jcrVar.s(); jcrVarS != null; jcrVarS = jcrVarS.s()) {
            if (((Boolean) fdapVar.invoke(jcrVarS)).booleanValue()) {
                return jcrVarS;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final juo b(jsl jslVar) {
        jsc jscVar = jslVar.c;
        juo juoVar = (juo) jsd.a(jscVar, jte.E);
        List list = (List) jsd.a(jscVar, jte.A);
        return juoVar == null ? list != null ? (juo) fcva.P(list) : null : juoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String c(jsl jslVar, Resources resources) throws Resources.NotFoundException {
        Collection collection;
        CharSequence charSequence;
        jsc jscVar = jslVar.c;
        Object objA = jsd.a(jscVar, jte.b);
        jue jueVar = (jue) jsd.a(jscVar, jte.I);
        jrw jrwVar = (jrw) jsd.a(jscVar, jte.x);
        Object string = null;
        if (jueVar != null) {
            int iOrdinal = jueVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new fctg();
                    }
                    if (objA == null) {
                        objA = resources.getString(R.string.indeterminate);
                    }
                } else if (jrwVar == null) {
                    jrwVar = null;
                } else if (jrw.a(jrwVar.a, 2) && objA == null) {
                    objA = resources.getString(R.string.state_off);
                }
            } else if (jrwVar != null) {
                if (jrw.a(jrwVar.a, 2) && objA == null) {
                    objA = resources.getString(R.string.state_on);
                }
            }
        }
        Boolean bool = (Boolean) jsd.a(jscVar, jte.H);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((jrwVar == null || !jrw.a(jrwVar.a, 4)) && objA == null) {
                objA = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        jrv jrvVar = (jrv) jsd.a(jscVar, jte.c);
        if (jrvVar != null) {
            if (jrvVar != jrv.a) {
                if (objA == null) {
                    fddm fddmVar = jrvVar.c;
                    float fFloatValue = ((Number) fddmVar.b()).floatValue() - ((Number) fddmVar.c()).floatValue() == 0.0f ? 0.0f : (jrvVar.b - ((Number) fddmVar.c()).floatValue()) / (((Number) fddmVar.b()).floatValue() - ((Number) fddmVar.c()).floatValue());
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    objA = resources.getString(R.string.template_percent, Integer.valueOf(fFloatValue == 0.0f ? 0 : fFloatValue == 1.0f ? 100 : fddu.i(Math.round(fFloatValue * 100.0f), 1, 99)));
                }
            } else if (objA == null) {
                objA = resources.getString(R.string.in_progress);
            }
        }
        jtn jtnVar = jte.E;
        if (jscVar.f(jtnVar)) {
            jsc jscVarF = jslVar.g().f();
            Collection collection2 = (Collection) jsd.a(jscVarF, jte.a);
            if ((collection2 == null || collection2.isEmpty()) && (((collection = (Collection) jsd.a(jscVarF, jte.A)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) jsd.a(jscVarF, jtnVar)) == null || charSequence.length() == 0))) {
                string = resources.getString(R.string.state_empty);
            }
        } else {
            string = objA;
        }
        return (String) string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(jsl jslVar) {
        return !jslVar.f().f(jte.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean e(jsl jslVar) {
        jsc jscVar = jslVar.c;
        jue jueVar = (jue) jsd.a(jscVar, jte.I);
        jrw jrwVar = (jrw) jsd.a(jscVar, jte.x);
        Boolean bool = (Boolean) jsd.a(jscVar, jte.H);
        boolean z = jueVar != null;
        if (bool != null) {
            bool.booleanValue();
            if (jrwVar == null || !jrw.a(jrwVar.a, 4)) {
                return true;
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(jsl jslVar) {
        return jslVar.b.s == kji.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(jsl jslVar, Resources resources) {
        jsc jscVar = jslVar.c;
        List list = (List) jsd.a(jscVar, jte.a);
        boolean z = ((list != null ? (String) fcva.P(list) : null) == null && b(jslVar) == null && c(jslVar, resources) == null && !e(jslVar)) ? false : true;
        if (jsp.a(jslVar)) {
            return false;
        }
        if (jscVar.b) {
            return true;
        }
        return jslVar.k() && z;
    }
}
