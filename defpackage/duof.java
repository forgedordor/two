package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import j$.nio.channels.DesugarChannels;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duof implements dugs {
    public final Executor a;
    private final Context b;
    private final dtvq c;
    private final ejwi d;
    private final duag e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duof(Context context, duag duagVar, dtvq dtvqVar, ejwi ejwiVar, Executor executor) {
        this.b = context;
        this.e = duagVar;
        this.c = dtvqVar;
        this.d = ejwiVar;
        this.a = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture a(dtqy dtqyVar) {
        durt.c("%s: Adding file group %s", "SharedPreferencesFileGroupsMetadata", dtqyVar.d);
        dtqy dtqyVarD = dutx.d(dtqyVar, (this.e.a() / 1000) + dtqyVar.l);
        ArrayList arrayList = new ArrayList();
        arrayList.add(dtqyVarD);
        return m(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture b() {
        Context context = this.b;
        ejwi ejwiVar = this.d;
        duuj.a(context, "gms_icing_mdd_groups", ejwiVar).edit().clear().commit();
        duuj.a(context, "gms_icing_mdd_group_key_properties", ejwiVar).edit().clear().commit();
        return k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture c() {
        return eika.k(d(), new eooz() { // from class: duoe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final List list = (List) obj;
                final ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    duof duofVar = this.a;
                    if (!it.hasNext()) {
                        return dvat.a(arrayList).b(new eooy() { // from class: duod
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                ArrayList arrayList2 = new ArrayList();
                                int i = 0;
                                while (true) {
                                    List list2 = list;
                                    if (i >= list2.size()) {
                                        return eork.i(arrayList2);
                                    }
                                    List list3 = arrayList;
                                    dtrw dtrwVar = (dtrw) list2.get(i);
                                    dtqy dtqyVar = (dtqy) eork.q((Future) list3.get(i));
                                    if (dtqyVar != null) {
                                        arrayList2.add(new duol(dtrwVar, dtqyVar));
                                    }
                                    i++;
                                }
                            }
                        }, duofVar.a);
                    }
                    arrayList.add(duofVar.g((dtrw) it.next()));
                }
            }
        }, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture d() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferencesA = duuj.a(this.b, "gms_icing_mdd_groups", this.d);
        SharedPreferences.Editor editorEdit = null;
        for (String str : sharedPreferencesA.getAll().keySet()) {
            try {
                arrayList.add(dutz.a(str));
            } catch (duty e) {
                durt.j(e, "Failed to deserialize groupKey:".concat(String.valueOf(str)));
                this.c.a();
                if (editorEdit == null) {
                    editorEdit = sharedPreferencesA.edit();
                }
                editorEdit.remove(str);
                durt.b("%s: Deleting null file group ", "SharedPreferencesFileGroupsMetadata");
            }
        }
        if (editorEdit != null) {
            editorEdit.commit();
        }
        return eork.i(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // defpackage.dugs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture e() throws IOException {
        List listB;
        IOException e;
        File fileB = dutz.b(this.b, this.d);
        try {
            FileInputStream fileInputStream = new FileInputStream(fileB);
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) fileB.length());
                try {
                    DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel()).read(byteBufferAllocate);
                    byteBufferAllocate.rewind();
                    listB = duug.b(byteBufferAllocate, dtqy.class, dtqy.a.getParserForType());
                } catch (IOException e2) {
                    e = e2;
                    listB = null;
                }
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    durt.k(e, "%s: IOException occurred while reading file groups.", "FileGroupsMetadataUtil");
                    if (listB == null) {
                    }
                    return eork.i(listB);
                }
                if (listB == null) {
                    int i = ekgb.d;
                    listB = ekoe.a;
                }
            } catch (IllegalArgumentException e4) {
                durt.k(e4, "%s: Exception while reading from stale groups into buffer.", "FileGroupsMetadataUtil");
                int i2 = ekgb.d;
                listB = ekoe.a;
            }
        } catch (FileNotFoundException unused) {
            durt.b("File %s not found while reading.", fileB.getAbsolutePath());
            int i3 = ekgb.d;
            listB = ekoe.a;
        }
        return eork.i(listB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture f() {
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture g(dtrw dtrwVar) {
        Context context = this.b;
        return eork.i((dtqy) duuj.c(duuj.a(context, "gms_icing_mdd_groups", this.d), dutz.c(dtrwVar), dtqy.a.getParserForType()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture h(dtrw dtrwVar) {
        Context context = this.b;
        return eork.i((dtry) duuj.c(duuj.a(context, "gms_icing_mdd_group_key_properties", this.d), dutz.c(dtrwVar), dtry.a.getParserForType()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture i(dtrw dtrwVar) {
        Context context = this.b;
        ejwi ejwiVar = this.d;
        return eork.i(Boolean.valueOf(duuj.h(duuj.a(context, "gms_icing_mdd_groups", ejwiVar), dutz.c(dtrwVar))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture j(List list) {
        SharedPreferences.Editor editorEdit = duuj.a(this.b, "gms_icing_mdd_groups", this.d).edit();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dtrw dtrwVar = (dtrw) it.next();
            durt.d("%s: Removing group %s %s", "SharedPreferencesFileGroupsMetadata", dtrwVar.c, dtrwVar.d);
            editorEdit.remove(duuj.e(dtrwVar));
        }
        return eork.i(Boolean.valueOf(editorEdit.commit()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture k() {
        n().delete();
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture l(dtrw dtrwVar, dtqy dtqyVar) {
        Context context = this.b;
        ejwi ejwiVar = this.d;
        return eork.i(Boolean.valueOf(duuj.i(duuj.a(context, "gms_icing_mdd_groups", ejwiVar), dutz.c(dtrwVar), dtqyVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dugs
    public final ListenableFuture m(List list) throws IOException {
        File fileN = n();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileN, true);
            try {
                ByteBuffer byteBufferA = duug.a(list);
                if (byteBufferA != null) {
                    DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileOutputStream.getChannel()).write(byteBufferA);
                }
                fileOutputStream.close();
                return eork.i(true);
            } catch (IOException unused) {
                durt.f("IOException occurred while writing file groups.");
                return eork.i(false);
            }
        } catch (FileNotFoundException unused2) {
            durt.g("File %s not found while writing.", fileN.getAbsolutePath());
            return eork.i(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final File n() {
        return dutz.b(this.b, this.d);
    }
}
