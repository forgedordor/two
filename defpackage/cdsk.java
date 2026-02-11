package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdsk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/linkpreview/LinkMetadataExtractor");
    private final List b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdsk(Set set) {
        set.getClass();
        this.b = fcva.al(fcva.ao(set), new cdsj());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:47:0x0117, B:27:0x00b4], limit reached: 54 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c4 -> B:45:0x010f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d7 -> B:35:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, URL url, feyt feytVar, fcxy fcxyVar) throws Throwable {
        cdsg cdsgVar;
        Iterator it;
        cdsi cdsiVar;
        cdsd cdsdVarA;
        URL url2 = url;
        if (fcxyVar instanceof cdsg) {
            cdsgVar = (cdsg) fcxyVar;
            int i = cdsgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdsgVar.d = i - Integer.MIN_VALUE;
            } else {
                cdsgVar = new cdsg(this, fcxyVar);
            }
        }
        Object obj = cdsgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cdsgVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            String str2 = feytVar.d;
            if (fdbq.f(str2, "image")) {
                String string = url2.toString();
                string.getClass();
                return new cdsf(string, url2, 3);
            }
            fgsk fgskVarA = fgsk.a();
            fgsi fgsiVar = fgskVarA.b;
            if (!fgsiVar.isEmpty()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/linkpreview/LinkMetadataExtractor", "extract", 40, "LinkMetadataExtractor.kt")).t("HTML parser errors: %s", fgsiVar);
            }
            if (!fdbq.f(str2, ConversationSuggestion.SUGGESTION_PROPERTY_TEXT) || !fdbq.f(feytVar.e, "html")) {
                return new cdsf(null, url2, 7);
            }
            cdsi cdsiVar2 = new cdsi(url2, fgskVarA, str);
            cdsd cdsdVar = new cdsd(null, null, null, 7);
            it = this.b.iterator();
            cdsiVar = cdsiVar2;
            cdsdVarA = cdsdVar;
            if (it.hasNext()) {
            }
            return new cdsf(cdsdVarA.a, cdsdVarA.b, cdsdVarA.c, url2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = cdsgVar.a;
        cdsdVarA = cdsgVar.g;
        cdsi cdsiVar3 = cdsgVar.f;
        URL url3 = cdsgVar.e;
        fctl.b(obj);
        Iterator it2 = obj2;
        cdsd cdsdVar2 = (cdsd) obj;
        if (cdsdVarA.a.length() == 0) {
            cdsdVarA = cdsd.a(cdsdVarA, cdsdVar2.a, null, null, 6);
        }
        if (cdsdVarA.c.length() == 0) {
            cdsdVarA = cdsd.a(cdsdVarA, null, null, cdsdVar2.c, 3);
        }
        if (cdsdVarA.b.length() == 0) {
            cdsdVarA = cdsd.a(cdsdVarA, null, cdsdVar2.b, null, 5);
        }
        cdsiVar = cdsiVar3;
        it = it2;
        url2 = url3;
        if (cdsdVarA.a.length() > 0 || cdsdVarA.b.length() <= 0 || cdsdVarA.c.length() <= 0) {
            if (it.hasNext()) {
                cdse cdseVar = (cdse) it.next();
                if (cdseVar.b(url2)) {
                    cdsgVar.e = url2;
                    cdsgVar.f = cdsiVar;
                    cdsgVar.g = cdsdVarA;
                    cdsgVar.a = it;
                    cdsgVar.d = 1;
                    Object objC = cdseVar.c(cdsiVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                    url3 = url2;
                    it2 = it;
                    cdsiVar3 = cdsiVar;
                    obj = objC;
                    cdsd cdsdVar22 = (cdsd) obj;
                    if (cdsdVarA.a.length() == 0) {
                    }
                    if (cdsdVarA.c.length() == 0) {
                    }
                    if (cdsdVarA.b.length() == 0) {
                    }
                    cdsiVar = cdsiVar3;
                    it = it2;
                    url2 = url3;
                }
                if (cdsdVarA.a.length() > 0) {
                }
                if (it.hasNext()) {
                }
            }
        }
        return new cdsf(cdsdVarA.a, cdsdVarA.b, cdsdVarA.c, url2);
    }
}
