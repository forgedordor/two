package defpackage;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duqp implements durd {
    private final duoc a;
    private final ecev b;
    private final dtqs c;
    private final String d;
    private final durk e;
    private final dtrw f;
    private final int g;
    private final long h;
    private final String i;
    private final dtpi j;
    private final Executor k;
    private final int l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duqp(duoc duocVar, ecev ecevVar, dtqs dtqsVar, int i, durk durkVar, dtrw dtrwVar, int i2, long j, String str, dtpi dtpiVar, Executor executor) {
        this.a = duocVar;
        this.b = ecevVar;
        this.c = dtqsVar;
        this.l = i;
        this.d = dutx.e(dtqsVar);
        this.e = durkVar;
        this.f = dtrwVar;
        this.g = i2;
        this.h = j;
        this.i = str;
        this.j = dtpiVar;
        this.k = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ListenableFuture c(duoc duocVar, dtqs dtqsVar, int i, final ecev ecevVar, final Uri uri, final String str, final durk durkVar, final dtpi dtpiVar, Executor executor) {
        return dvaq.e(e(duocVar, duob.a(dtqsVar, i), executor)).g(new eooz() { // from class: duql
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                int i2 = ((dtsh) obj).h;
                ecev ecevVar2 = ecevVar;
                String str2 = str;
                Uri uri2 = uri;
                if (i2 >= dtpiVar.f()) {
                    durk durkVar2 = durkVar;
                    durt.c("%s: Checksum mismatch detected but the has already reached retry limit! Skipping removal for file %s", "DownloaderCallbackImpl", str2);
                    durkVar2.l(1115);
                } else {
                    durt.b("%s: Removing file and marking as corrupted due to checksum mismatch", "DownloaderCallbackImpl");
                    try {
                        ecevVar2.f(uri2);
                    } catch (IOException e) {
                        durt.k(e, "%s: Failed to remove corrupted file %s", "DownloaderCallbackImpl", str2);
                        return eork.h(e);
                    }
                }
                return eorv.a;
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ListenableFuture d(final dtru dtruVar, dtqs dtqsVar, int i, final duoc duocVar, Executor executor) {
        final dtsd dtsdVarA = duob.a(dtqsVar, i);
        return dvaq.e(e(duocVar, dtsdVarA, executor)).g(new eooz() { // from class: duqj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) obj;
                dtsg dtsgVar = (dtsg) dtshVar.toBuilder();
                dtsgVar.copyOnWrite();
                dtsh dtshVar2 = (dtsh) dtsgVar.instance;
                dtru dtruVar2 = dtruVar;
                dtshVar2.d = dtruVar2.h;
                dtshVar2.b |= 2;
                if (dtruVar2.equals(dtru.CORRUPTED)) {
                    int i2 = dtshVar.h + 1;
                    dtsgVar.copyOnWrite();
                    dtsh dtshVar3 = (dtsh) dtsgVar.instance;
                    dtshVar3.b |= 32;
                    dtshVar3.h = i2;
                }
                return duocVar.h(dtsdVarA, (dtsh) dtsgVar.build());
            }
        }, executor).g(new eooz() { // from class: duqk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    return eorv.a;
                }
                durt.h("%s: Unable to write back download info for file entry with %s", "DownloaderCallbackImpl", dtsdVarA);
                dtov dtovVarA = dtox.a();
                dtovVarA.a = dtow.UNABLE_TO_UPDATE_FILE_STATE_ERROR;
                return eork.h(dtovVarA.a());
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ListenableFuture e(duoc duocVar, final dtsd dtsdVar, Executor executor) {
        return eika.k(duocVar.e(dtsdVar), new eooz() { // from class: duqo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) obj;
                if (dtshVar != null) {
                    return eork.i(dtshVar);
                }
                durt.h("%s: Shared file not found, newFileKey = %s", "DownloaderCallbackImpl", dtsdVar);
                dtov dtovVarA = dtox.a();
                dtovVarA.a = dtow.SHARED_FILE_NOT_FOUND_ERROR;
                return eork.h(dtovVarA.a());
            }
        }, executor);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0135, code lost:
    
        r0 = r24.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0137, code lost:
    
        r0.c(r25, new defpackage.ecgy());
        r0.g(r25, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0144, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0145, code lost:
    
        defpackage.durt.k(r0, "%s: Failed to apply defrag download transform for file %s.", "DownloaderCallbackImpl", r25);
        r2 = defpackage.dtox.a();
        r2.a = defpackage.dtow.DOWNLOAD_TRANSFORM_IO_ERROR;
        r2.c = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015f, code lost:
    
        throw r2.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0160 A[EDGE_INSN: B:127:0x0160->B:50:0x0160 BREAK  A[LOOP:0: B:40:0x0124->B:147:?], EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.durd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture a(Uri uri) throws dtox, IOException {
        char c;
        char c2;
        int i;
        eoiq eoiqVar;
        String str;
        eoir eoirVar;
        durt.c("%s: Successfully downloaded file %s", "DownloaderCallbackImpl", this.d);
        dtqs dtqsVar = this.c;
        String str2 = (dtqsVar.b & 32) != 0 ? dtqsVar.i : dtqsVar.g;
        try {
            ecev ecevVar = this.b;
            duqr.c(ecevVar, dtqsVar, uri, str2);
            if ((dtqsVar.b & 32) != 0) {
                Uri uriA = duqq.a(uri);
                if (dutx.g(dtqsVar)) {
                    durk durkVar = this.e;
                    dtrw dtrwVar = this.f;
                    int i2 = this.g;
                    long j = this.h;
                    String str3 = this.i;
                    String str4 = dtqsVar.c;
                    try {
                        ecevVar.c(uri, new durf(uriA));
                        try {
                            eoiqVar = (eoiq) eoir.a.createBuilder();
                            c = 0;
                        } catch (IOException e) {
                            e = e;
                            c = 0;
                        }
                        try {
                            str = dtrwVar.c;
                            eoiqVar.copyOnWrite();
                            c2 = 1;
                        } catch (IOException e2) {
                            e = e2;
                            c2 = 1;
                            i = 2;
                            Object[] objArr = new Object[i];
                            objArr[c] = "DownloaderCallbackImpl";
                            objArr[c2] = uri;
                            durt.e(e, "%s: Failed to get file size or delete zip file %s.", objArr);
                            return d(dtru.DOWNLOAD_COMPLETE, this.c, this.l, this.a, this.k);
                        }
                        try {
                            eoirVar = (eoir) eoiqVar.instance;
                            str.getClass();
                            i = 2;
                        } catch (IOException e3) {
                            e = e3;
                            i = 2;
                            Object[] objArr2 = new Object[i];
                            objArr2[c] = "DownloaderCallbackImpl";
                            objArr2[c2] = uri;
                            durt.e(e, "%s: Failed to get file size or delete zip file %s.", objArr2);
                            return d(dtru.DOWNLOAD_COMPLETE, this.c, this.l, this.a, this.k);
                        }
                        try {
                            eoirVar.b |= 1;
                            eoirVar.c = str;
                            eoiqVar.copyOnWrite();
                            eoir eoirVar2 = (eoir) eoiqVar.instance;
                            eoirVar2.b |= 2;
                            eoirVar2.d = i2;
                            eoiqVar.copyOnWrite();
                            eoir eoirVar3 = (eoir) eoiqVar.instance;
                            eoirVar3.b |= 64;
                            eoirVar3.i = j;
                            eoiqVar.copyOnWrite();
                            eoir eoirVar4 = (eoir) eoiqVar.instance;
                            str3.getClass();
                            eoirVar4.b |= 128;
                            eoirVar4.j = str3;
                            String str5 = dtrwVar.d;
                            eoiqVar.copyOnWrite();
                            eoir eoirVar5 = (eoir) eoiqVar.instance;
                            str5.getClass();
                            eoirVar5.b |= 4;
                            eoirVar5.e = str5;
                            durkVar.o((eoir) eoiqVar.build(), 5, ((Long) ecevVar.c(uriA, new echj())).longValue(), ecevVar.a(uri), str4, 0);
                            ecevVar.f(uri);
                        } catch (IOException e4) {
                            e = e4;
                            Object[] objArr22 = new Object[i];
                            objArr22[c] = "DownloaderCallbackImpl";
                            objArr22[c2] = uri;
                            durt.e(e, "%s: Failed to get file size or delete zip file %s.", objArr22);
                            return d(dtru.DOWNLOAD_COMPLETE, this.c, this.l, this.a, this.k);
                        }
                    } catch (IOException e5) {
                        durt.k(e5, "%s: Failed to apply zip download transform for file %s.", "DownloaderCallbackImpl", uri);
                        dtov dtovVarA = dtox.a();
                        dtovVarA.a = dtow.DOWNLOAD_TRANSFORM_IO_ERROR;
                        dtovVarA.c = e5;
                        throw dtovVarA.a();
                    }
                } else {
                    int i3 = 1;
                    dtqs dtqsVar2 = this.c;
                    if ((dtqsVar2.b & 32) == 0) {
                        try {
                            Uri.Builder builderBuildUpon = uri.buildUpon();
                            exyx exyxVar = dtqsVar2.h;
                            if (exyxVar == null) {
                                exyxVar = exyx.a;
                            }
                            Uri uriBuild = builderBuildUpon.encodedFragment(echy.a(exyxVar)).build();
                            durk durkVar2 = this.e;
                            ecev ecevVar2 = this.b;
                            dtrw dtrwVar2 = this.f;
                            int i4 = this.g;
                            long j2 = this.h;
                            String str6 = this.i;
                            dtqs dtqsVar3 = this.c;
                            try {
                                InputStream inputStream = (InputStream) ecevVar2.c(uriBuild, new echh());
                                try {
                                    OutputStream outputStream = (OutputStream) ecevVar2.c(uriA, new echm());
                                    try {
                                        elec.a(inputStream, outputStream);
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        try {
                                            if ((dtqsVar3.b & 32) != 0) {
                                                exyx exyxVar2 = dtqsVar3.h;
                                                if (exyxVar2 == null) {
                                                    exyxVar2 = exyx.a;
                                                }
                                                Iterator<E> it = exyxVar2.b.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    int i5 = i3;
                                                    if (((exyv) it.next()).b == i5) {
                                                        long jA = ecevVar2.a(uriA);
                                                        long jA2 = ecevVar2.a(uriBuild);
                                                        if (jA > jA2) {
                                                            eoiq eoiqVar2 = (eoiq) eoir.a.createBuilder();
                                                            String str7 = dtrwVar2.c;
                                                            eoiqVar2.copyOnWrite();
                                                            eoir eoirVar6 = (eoir) eoiqVar2.instance;
                                                            str7.getClass();
                                                            eoirVar6.b |= 1;
                                                            eoirVar6.c = str7;
                                                            eoiqVar2.copyOnWrite();
                                                            eoir eoirVar7 = (eoir) eoiqVar2.instance;
                                                            eoirVar7.b |= 2;
                                                            eoirVar7.d = i4;
                                                            eoiqVar2.copyOnWrite();
                                                            eoir eoirVar8 = (eoir) eoiqVar2.instance;
                                                            eoirVar8.b |= 64;
                                                            eoirVar8.i = j2;
                                                            eoiqVar2.copyOnWrite();
                                                            eoir eoirVar9 = (eoir) eoiqVar2.instance;
                                                            str6.getClass();
                                                            eoirVar9.b |= 128;
                                                            eoirVar9.j = str6;
                                                            String str8 = dtrwVar2.d;
                                                            eoiqVar2.copyOnWrite();
                                                            eoir eoirVar10 = (eoir) eoiqVar2.instance;
                                                            str8.getClass();
                                                            eoirVar10.b |= 4;
                                                            eoirVar10.e = str8;
                                                            durkVar2.o((eoir) eoiqVar2.build(), 3, jA, jA2, dtqsVar3.c, 0);
                                                        }
                                                    } else {
                                                        i3 = i5;
                                                    }
                                                }
                                            }
                                            ecevVar2.f(uriBuild);
                                        } catch (IOException e6) {
                                            durt.e(e6, "%s: Failed to get file size or delete compress file %s.", "DownloaderCallbackImpl", uriBuild);
                                        }
                                        int iA = dtqr.a(this.c.f);
                                        if (iA == 0 || iA != 2) {
                                            if (!duqr.d(this.b, uriA, this.d)) {
                                                durt.h("%s: Final file checksum verification failed. %s.", "DownloaderCallbackImpl", uriA);
                                                dtov dtovVarA2 = dtox.a();
                                                dtovVarA2.a = dtow.FINAL_FILE_CHECKSUM_MISMATCH_ERROR;
                                                throw dtovVarA2.a();
                                            }
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } catch (IOException e7) {
                                durt.k(e7, "%s: Failed to apply download transform for file %s.", "DownloaderCallbackImpl", uriBuild);
                                dtov dtovVarA3 = dtox.a();
                                dtovVarA3.a = dtow.DOWNLOAD_TRANSFORM_IO_ERROR;
                                dtovVarA3.c = e7;
                                throw dtovVarA3.a();
                            }
                        } catch (IllegalArgumentException e8) {
                            durt.k(e8, "%s: Exception while trying to serialize download transform", "DownloaderCallbackImpl");
                            dtov dtovVarA4 = dtox.a();
                            dtovVarA4.a = dtow.UNABLE_TO_SERIALIZE_DOWNLOAD_TRANSFORM_ERROR;
                            dtovVarA4.c = e8;
                            throw dtovVarA4.a();
                        }
                    } else {
                        exyx exyxVar3 = dtqsVar2.h;
                        if (exyxVar3 == null) {
                            exyxVar3 = exyx.a;
                        }
                        Iterator<E> it2 = exyxVar3.b.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((exyv) it2.next()).b == 6) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            return d(dtru.DOWNLOAD_COMPLETE, this.c, this.l, this.a, this.k);
        } catch (dtox e9) {
            if (!e9.a.equals(dtow.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR)) {
                return eork.h(e9);
            }
            duoc duocVar = this.a;
            dtqs dtqsVar4 = this.c;
            int i6 = this.l;
            ecev ecevVar3 = this.b;
            String str9 = this.d;
            durk durkVar3 = this.e;
            dtpi dtpiVar = this.j;
            Executor executor = this.k;
            return dvaq.e(c(duocVar, dtqsVar4, i6, ecevVar3, uri, str9, durkVar3, dtpiVar, executor)).d(IOException.class, new eooz() { // from class: duqm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    e9.addSuppressed((IOException) obj);
                    return eorv.a;
                }
            }, executor).g(new eooz() { // from class: duqn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return eork.h(e9);
                }
            }, executor);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.durd
    public final ListenableFuture b(dtox dtoxVar) {
        durt.c("%s: Failed to download file %s", "DownloaderCallbackImpl", this.d);
        if (dtoxVar.a.equals(dtow.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR)) {
            return d(dtru.CORRUPTED, this.c, this.l, this.a, this.k);
        }
        return d(dtru.DOWNLOAD_FAILED, this.c, this.l, this.a, this.k);
    }
}
