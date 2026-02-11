package defpackage;

import android.os.Bundle;
import com.google.android.gms.appdatasearch.SearchResults;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbje {
    final /* synthetic */ SearchResults a;
    private final dbjf b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbje(SearchResults searchResults, int i, dbjf dbjfVar) {
        this.a = searchResults;
        this.b = dbjfVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        String[] strArr;
        SearchResults searchResults = this.a;
        int[] iArr = searchResults.h;
        String str = (iArr == null || (strArr = searchResults.i) == null) ? null : strArr[iArr[this.c]];
        if (str == null) {
            return null;
        }
        return str.substring(str.indexOf(45) + 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b() {
        byte[] bArr;
        dbjf dbjfVar = this.b;
        if (dbjfVar.b == null) {
            SearchResults searchResults = this.a;
            int[] iArr = searchResults.b;
            if (iArr == null || (bArr = searchResults.c) == null) {
                return null;
            }
            dbjfVar.b = new dbjd(iArr, bArr);
        }
        dbjd dbjdVar = dbjfVar.b;
        dbjdVar.a(this.c);
        try {
            return new String(dbjdVar.d, dbjdVar.b, dbjdVar.c[dbjdVar.a], "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ByteBuffer c() {
        Map map;
        dbjd dbjdVar;
        Bundle[] bundleArr;
        Bundle[] bundleArr2;
        SearchResults searchResults = this.a;
        int[] iArr = searchResults.h;
        if (iArr != null) {
            Map[] mapArr = this.b.c;
            if (mapArr != null) {
                map = mapArr[iArr[this.c]];
                if (map == null) {
                    map = new HashMap();
                }
                dbjdVar = (dbjd) map.get("thing_proto");
            } else {
                map = null;
                dbjdVar = null;
            }
            if (dbjdVar == null && (bundleArr = searchResults.e) != null && (bundleArr2 = searchResults.f) != null) {
                int i = this.c;
                int[] intArray = bundleArr[iArr[i]].getIntArray("thing_proto");
                byte[] byteArray = bundleArr2[iArr[i]].getByteArray("thing_proto");
                if (intArray == null || byteArray == null) {
                    dbjdVar = null;
                } else {
                    dbjdVar = new dbjd(intArray, byteArray);
                    if (map != null) {
                        map.put("thing_proto", dbjdVar);
                    }
                }
            }
        }
        if (dbjdVar == null) {
            return null;
        }
        dbjdVar.a(this.c);
        return ByteBuffer.wrap(dbjdVar.d, dbjdVar.b, dbjdVar.c[dbjdVar.a]).asReadOnlyBuffer();
    }
}
