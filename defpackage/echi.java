package defpackage;

import android.net.Uri;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class echi implements ecer {
    public boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[Catch: IOException -> 0x0051, TRY_ENTER, TryCatch #0 {IOException -> 0x0051, blocks: (B:3:0x0008, B:5:0x000e, B:20:0x0049, B:16:0x0031, B:17:0x0039, B:19:0x003f, B:22:0x004d), top: B:28:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(ecev ecevVar, Uri uri, List list) {
        File file;
        echf echfVar = new echf();
        echfVar.c();
        try {
            if (!ecevVar.i(uri)) {
                ecevVar.f(uri);
                return;
            }
            if (this.a) {
                try {
                    file = (File) ecevVar.c(uri, echfVar);
                } catch (Exception unused) {
                }
                if (file == null || !file.exists()) {
                    Iterator it = ecevVar.b(uri).iterator();
                    while (it.hasNext()) {
                        b(ecevVar, (Uri) it.next(), list);
                    }
                } else if ((Os.lstat(file.getAbsolutePath()).st_mode & OsConstants.S_IFLNK) == 0) {
                }
            }
            ecevVar.e(uri);
        } catch (IOException e) {
            list.add(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecer
    public final /* bridge */ /* synthetic */ Object a(eceq eceqVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        b(eceqVar.a, eceqVar.f, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        IOException iOException = new IOException("Failed to delete one or more files");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iOException.addSuppressed((IOException) it.next());
        }
        throw iOException;
    }
}
