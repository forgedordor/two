package defpackage;

import com.google.android.libraries.compose.tenor.rest.Media;
import com.google.android.libraries.compose.tenor.rest.MediaResult;
import com.google.android.libraries.compose.tenor.rest.MediaResultsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpbb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final doyt b(MediaResult mediaResult) {
        return new doyt(mediaResult.getId(), mediaResult.title(), mediaResult.getUrl(), c(mediaResult.getMedia(), true), doar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List c(List list, boolean z) {
        list.getClass();
        Map map = (Map) fcva.N(list);
        List list2 = null;
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (fdgn.n((String) entry.getKey(), "_transparent")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (true == linkedHashMap.isEmpty()) {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                List listD = d(linkedHashMap);
                if (true != listD.isEmpty()) {
                    list2 = listD;
                }
            }
        }
        return list2 == null ? d(map) : list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final List d(Map map) {
        fcti fctiVar;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            doau doauVar = null;
            switch (str.hashCode()) {
                case -2135306193:
                    if (str.equals("mediumgif")) {
                        fctiVar = new fcti(doin.c, dogt.a);
                        break;
                    } else {
                        fctiVar = null;
                        break;
                    }
                case -2029227364:
                    if (str.equals("tinywebp")) {
                        fctiVar = new fcti(doin.b, dohj.a);
                        break;
                    }
                    break;
                case -1834888913:
                    if (str.equals("webp_transparent")) {
                        fctiVar = new fcti(doin.d, dohj.a);
                        break;
                    }
                    break;
                case -1769509743:
                    if (str.equals("mediumwebp")) {
                        fctiVar = new fcti(doin.c, dohj.a);
                        break;
                    }
                    break;
                case -1724511197:
                    if (str.equals("nanogif_transparent")) {
                        fctiVar = new fcti(doin.a, dogt.a);
                        break;
                    }
                    break;
                case -1312400188:
                    if (str.equals("tinygif")) {
                        fctiVar = new fcti(doin.b, dogt.a);
                        break;
                    }
                    break;
                case -687548764:
                    if (!str.equals("mediumwebp_transparent")) {
                    }
                    break;
                case -426197694:
                    if (!str.equals("mediumgif_transparent")) {
                    }
                    break;
                case 102340:
                    if (str.equals("gif")) {
                        fctiVar = new fcti(doin.d, dogt.a);
                        break;
                    }
                    break;
                case 3645340:
                    if (!str.equals("webp")) {
                    }
                    break;
                case 1199359319:
                    if (!str.equals("gif_transparent")) {
                    }
                    break;
                case 1601573463:
                    if (!str.equals("tinygif_transparent")) {
                    }
                    break;
                case 1723181200:
                    if (!str.equals("nanogif")) {
                    }
                    break;
                case 1879482448:
                    if (str.equals("nanowebp")) {
                        fctiVar = new fcti(doin.a, dohj.a);
                        break;
                    }
                    break;
                case 2014405603:
                    if (!str.equals("nanowebp_transparent")) {
                    }
                    break;
                case 2043814959:
                    if (!str.equals("tinywebp_transparent")) {
                    }
                    break;
            }
            if (fctiVar != null) {
                Object obj = fctiVar.a;
                dohm dohmVar = (dohm) fctiVar.b;
                Media media = (Media) entry.getValue();
                doauVar = new doau((doin) obj, dohmVar, media.getUrl(), ((Number) fcva.N(media.getDims())).intValue(), ((Number) fcva.S(media.getDims())).intValue(), media.getSize(), doar.a);
            }
            if (doauVar != null) {
                arrayList.add(doauVar);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdkf fdkfVar, fdap fdapVar, fcxy fcxyVar) {
        dpba dpbaVar;
        fdap fdapVar2;
        if (fcxyVar instanceof dpba) {
            dpbaVar = (dpba) fcxyVar;
            int i = dpbaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpbaVar.d = i - Integer.MIN_VALUE;
            } else {
                dpbaVar = new dpba(this, fcxyVar);
            }
        }
        Object objC = dpbaVar.b;
        Object obj = fcyl.a;
        int i2 = dpbaVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            dpbaVar.a = fdapVar;
            dpbaVar.d = 1;
            objC = fdkfVar.c(dpbaVar);
            fdapVar2 = fdapVar;
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dpbaVar.a;
            fctl.b(objC);
            fdapVar2 = obj2;
        }
        List<MediaResult> results = ((MediaResultsResponse) objC).getResults();
        if (results == null) {
            return fcvo.a;
        }
        ArrayList arrayList = new ArrayList(fcva.p(results, 10));
        Iterator<T> it = results.iterator();
        while (it.hasNext()) {
            arrayList.add(fdapVar2.invoke(it.next()));
        }
        return arrayList;
    }
}
