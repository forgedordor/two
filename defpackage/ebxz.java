package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebxz {
    public final ebyd a;
    public final Object b = new Object();
    public final String c;
    public final Locale d;
    public final String e;
    public final etyr f;
    public ListenableFuture g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebxz(ebyd ebydVar, String str, Locale locale, etyr etyrVar) {
        this.a = ebydVar;
        this.c = str;
        this.d = locale;
        this.f = etyrVar;
        this.e = ebye.b(str, locale, etyrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture a() {
        String str = this.e;
        Log.d("MetadataFetcher", "load() started for cache key ".concat(String.valueOf(str)));
        synchronized (this.b) {
            if (this.g != null) {
                Log.d("MetadataFetcher", a.v(str, "load() returned cached future for cache key "));
                return this.g;
            }
            eosc eoscVar = ((ebvc) this.a).b;
            ListenableFuture listenableFutureF = eooq.f(eooh.g(eoscVar.submit(new Callable() { // from class: ebxv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() throws IOException {
                    ebxz ebxzVar = this.a;
                    File fileB = ebxzVar.b();
                    if (!fileB.exists()) {
                        ebyd ebydVar = ebxzVar.a;
                        etzc etzcVarR = ((ebvc) ebydVar).r(ebxzVar.c, ebxzVar.d, ebxzVar.f);
                        etzcVarR.copyOnWrite();
                        etzd etzdVar = (etzd) etzcVarR.instance;
                        etzd etzdVar2 = etzd.a;
                        etzdVar.h = evsn.emptyProtobufList();
                        etzcVarR.copyOnWrite();
                        ((etzd) etzcVarR.instance).e = evsn.emptyProtobufList();
                        File file = new File(ebydVar.s(), ebye.a(Long.toString(Arrays.hashCode(((etzd) etzcVarR.build()).toByteArray()))));
                        if (file.exists() && !fileB.exists()) {
                            try {
                                if (file.renameTo(fileB)) {
                                    Log.d("MetadataFetcher", "Successfully renamed the old cache file.");
                                    file = fileB;
                                } else {
                                    Log.w("MetadataFetcher", "Failed to renamed the old cache file.");
                                }
                            } catch (Exception e) {
                                Log.w("MetadataFetcher", "Failed to renamed the old cache file.", e);
                            }
                        }
                        if (file.exists()) {
                            fileB = file;
                        }
                    }
                    try {
                        etyg etygVar = (etyg) etyh.a.createBuilder();
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(fileB), 32768);
                        try {
                            etygVar.mergeFrom((InputStream) gZIPInputStream);
                            gZIPInputStream.close();
                            return (etyh) etygVar.build();
                        } catch (Throwable th) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e2) {
                        Log.d("MetadataFetcher", "Cached file " + fileB.getName() + " doesn't exist.");
                        throw e2;
                    } catch (IOException e3) {
                        Log.w("MetadataFetcher", "Unexpected error reading cached file ".concat(String.valueOf(fileB.getName())), e3);
                        throw e3;
                    }
                }
            }), Throwable.class, new eooz() { // from class: ebxw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:39:0x017b  */
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // defpackage.eooz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a(Object obj) throws JSONException {
                    ebxz ebxzVar;
                    final ebvc ebvcVar;
                    ListenableFuture listenableFutureN;
                    ebvc ebvcVar2;
                    ListenableFuture listenableFutureH;
                    Uri.Builder builderBuildUpon;
                    JSONObject jSONObject;
                    etzd etzdVar;
                    JSONObject jSONObject2;
                    etyd etydVar;
                    JSONObject jSONObject3;
                    eryv eryvVar;
                    JSONObject jSONObject4;
                    ebxz ebxzVar2 = this.a;
                    ebyd ebydVar = ebxzVar2.a;
                    ebvc ebvcVar3 = (ebvc) ebydVar;
                    String str2 = ebxzVar2.c;
                    etzd etzdVar2 = (etzd) ebvcVar3.r(str2, ebxzVar2.d, ebxzVar2.f).build();
                    etye etyeVar = (etye) etyf.a.createBuilder();
                    etyeVar.copyOnWrite();
                    etyf etyfVar = (etyf) etyeVar.instance;
                    etzdVar2.getClass();
                    etyfVar.c = etzdVar2;
                    etyfVar.b |= 1;
                    final etyf etyfVar2 = (etyf) etyeVar.build();
                    ejwi ejwiVar = ebvcVar3.d;
                    if (ejwiVar.g()) {
                        ejwi ejwiVar2 = ebvcVar3.e;
                        if (ejwiVar2.g()) {
                            try {
                                builderBuildUpon = ((Uri) ejwiVar2.c()).buildUpon();
                                jSONObject = new JSONObject();
                                etzdVar = etyfVar2.c;
                                if (etzdVar == null) {
                                    etzdVar = etzd.a;
                                }
                                jSONObject2 = new JSONObject();
                                etydVar = etzdVar.c;
                                if (etydVar == null) {
                                    etydVar = etyd.a;
                                }
                                jSONObject3 = new JSONObject();
                                eryvVar = etydVar.c;
                                if (eryvVar == null) {
                                    eryvVar = eryv.a;
                                }
                                jSONObject4 = new JSONObject();
                                ebxzVar = ebxzVar2;
                                ebvcVar2 = ebvcVar3;
                            } catch (JSONException e) {
                                e = e;
                                ebxzVar = ebxzVar2;
                                ebvcVar2 = ebvcVar3;
                            }
                            try {
                                ebyi.b(jSONObject4, "client_id", Integer.valueOf(eryvVar.b));
                                ebyi.a(jSONObject4, BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION, eryvVar.c);
                                ebyi.d(jSONObject3, "client", jSONObject4);
                                ebyi.a(jSONObject3, "locale", etydVar.d);
                                ebyi.a(jSONObject3, "country", etydVar.e);
                                ebyi.c(jSONObject3, "experiment_ids", etydVar.f);
                                ebyi.d(jSONObject2, "common_context", jSONObject3);
                                ebyi.a(jSONObject2, "metadata_version", etzdVar.d);
                                ebyi.c(jSONObject2, "device_favorite_packs", etzdVar.e);
                                ebyi.b(jSONObject2, "resolution", Integer.valueOf(etzdVar.f));
                                etyr etyrVar = etzdVar.g;
                                if (etyrVar == null) {
                                    etyrVar = etyr.a;
                                }
                                JSONObject jSONObject5 = new JSONObject();
                                ebyi.c(jSONObject5, "default_packs", etyrVar.b);
                                ebyi.c(jSONObject5, "hidden_packs", etyrVar.c);
                                ebyi.c(jSONObject5, "pack_order", etyrVar.d);
                                ebyi.c(jSONObject5, "default_stickers", etyrVar.e);
                                ebyi.d(jSONObject2, "market_config", jSONObject5);
                                ebyi.d(jSONObject, "user_context", jSONObject2);
                                etyj etyjVar = etyfVar2.d;
                                if (etyjVar == null) {
                                    etyjVar = etyj.a;
                                }
                                JSONObject jSONObject6 = new JSONObject();
                                ebyi.a(jSONObject6, "raw_query", etyjVar.b);
                                if (etyjVar.c) {
                                    jSONObject6.putOpt("favorite_only", true);
                                }
                                ebyi.d(jSONObject, "search_criteria", jSONObject6);
                                listenableFutureH = eooh.f(((ebyf) ejwiVar.c()).a(builderBuildUpon.appendQueryParameter("$req", jSONObject.toString()).build().toString()), Throwable.class, new ejvr() { // from class: ebuu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        Log.w("ExpressiveStickerClient", "Fetch failed.", (Throwable) obj2);
                                        return null;
                                    }
                                }, ((ebvc) ebydVar).b);
                                ebxs ebxsVar = ((ebvc) ebydVar).f;
                                ebxsVar.a = str2;
                                ebxsVar.g(3);
                            } catch (JSONException e2) {
                                e = e2;
                                listenableFutureH = eork.h(e);
                                ebvcVar = ebvcVar2;
                                listenableFutureN = eooq.f(listenableFutureH, new ejvr() { // from class: ebuz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: BuilderType */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        byte[] bArr = (byte[]) obj2;
                                        if (bArr == null) {
                                            throw new IllegalArgumentException("Response content data cannot be empty.");
                                        }
                                        try {
                                            return (etyh) ((etyg) ((etyg) etyh.a.createBuilder()).mergeFrom(bArr)).build();
                                        } catch (evtj e3) {
                                            throw new IllegalArgumentException("Response has protocol buffer issue.", e3);
                                        }
                                    }
                                }, ebvcVar.b);
                                eork.r(listenableFutureN, new ebvb(ebvcVar, str2), ebvcVar.b);
                                final ebxz ebxzVar3 = ebxzVar;
                                return eooq.f(listenableFutureN, new ejvr() { // from class: ebxu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) throws IOException {
                                        ebxz ebxzVar4 = ebxzVar3;
                                        etyh etyhVar = (etyh) obj2;
                                        File fileB = ebxzVar4.b();
                                        try {
                                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(fileB), 32768);
                                            try {
                                                etyhVar.writeTo(gZIPOutputStream);
                                                gZIPOutputStream.close();
                                                SharedPreferences.Editor editorEdit = ((ebvc) ebxzVar4.a).a.getSharedPreferences("expressive_sticker_client_prefs", 0).edit();
                                                String str3 = ebxzVar4.c;
                                                editorEdit.putString("last_cached_metadata_version", str3).apply();
                                                Log.d("MetadataFetcher", a.v(str3, "Save last cached metadata version: "));
                                                return etyhVar;
                                            } finally {
                                            }
                                        } catch (IOException e3) {
                                            Log.w("MetadataFetcher", "Failed to cache ".concat(String.valueOf(fileB.getName())), e3);
                                            ((ebvc) ebxzVar4.a).f.g(46);
                                            return etyhVar;
                                        }
                                    }
                                }, ((ebvc) ebxzVar3.a).b);
                            }
                            ebvcVar = ebvcVar2;
                            listenableFutureN = eooq.f(listenableFutureH, new ejvr() { // from class: ebuz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: BuilderType */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    byte[] bArr = (byte[]) obj2;
                                    if (bArr == null) {
                                        throw new IllegalArgumentException("Response content data cannot be empty.");
                                    }
                                    try {
                                        return (etyh) ((etyg) ((etyg) etyh.a.createBuilder()).mergeFrom(bArr)).build();
                                    } catch (evtj e3) {
                                        throw new IllegalArgumentException("Response has protocol buffer issue.", e3);
                                    }
                                }
                            }, ebvcVar.b);
                        } else {
                            ebxzVar = ebxzVar2;
                            ebvcVar = ebvcVar3;
                            listenableFutureN = eork.n(new eooy() { // from class: ebuv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooy
                                public final ListenableFuture a() {
                                    ebvc ebvcVar4 = ebvcVar;
                                    ebvcVar4.t();
                                    ebvcVar4.f.g(3);
                                    etza etzaVar = (etza) ebvcVar4.c.get();
                                    fbnd fbndVar = etzaVar.a;
                                    fbrk fbrkVarA = etzb.a;
                                    if (fbrkVarA == null) {
                                        synchronized (etzb.class) {
                                            fbrkVarA = etzb.a;
                                            if (fbrkVarA == null) {
                                                fbrh fbrhVarA = fbrk.a();
                                                fbrhVarA.c = fbrj.UNARY;
                                                fbrhVarA.d = fbrk.c("google.internal.expression.sticker.v1.StickerService", "ListStickerPacks");
                                                fbrhVarA.b();
                                                etyf etyfVar3 = etyf.a;
                                                evrr evrrVar = fcrj.a;
                                                fbrhVarA.a = new fcrh(etyfVar3);
                                                fbrhVarA.b = new fcrh(etyh.a);
                                                fbrkVarA = fbrhVarA.a();
                                                etzb.a = fbrkVarA;
                                            }
                                        }
                                    }
                                    return fcrw.a(fbndVar.a(fbrkVarA, etzaVar.b), etyfVar2);
                                }
                            }, ebvcVar.b);
                        }
                    }
                    eork.r(listenableFutureN, new ebvb(ebvcVar, str2), ebvcVar.b);
                    final ebxz ebxzVar32 = ebxzVar;
                    return eooq.f(listenableFutureN, new ejvr() { // from class: ebxu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) throws IOException {
                            ebxz ebxzVar4 = ebxzVar32;
                            etyh etyhVar = (etyh) obj2;
                            File fileB = ebxzVar4.b();
                            try {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(fileB), 32768);
                                try {
                                    etyhVar.writeTo(gZIPOutputStream);
                                    gZIPOutputStream.close();
                                    SharedPreferences.Editor editorEdit = ((ebvc) ebxzVar4.a).a.getSharedPreferences("expressive_sticker_client_prefs", 0).edit();
                                    String str3 = ebxzVar4.c;
                                    editorEdit.putString("last_cached_metadata_version", str3).apply();
                                    Log.d("MetadataFetcher", a.v(str3, "Save last cached metadata version: "));
                                    return etyhVar;
                                } finally {
                                }
                            } catch (IOException e3) {
                                Log.w("MetadataFetcher", "Failed to cache ".concat(String.valueOf(fileB.getName())), e3);
                                ((ebvc) ebxzVar4.a).f.g(46);
                                return etyhVar;
                            }
                        }
                    }, ((ebvc) ebxzVar32.a).b);
                }
            }, eoscVar), new ejvr() { // from class: ebxx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    etyh etyhVar = (etyh) obj;
                    LinkedHashMap linkedHashMapJ = ekmi.j(etyhVar.b.size());
                    Iterator<E> it = etyhVar.b.iterator();
                    while (it.hasNext()) {
                        etyu etyuVar = ((etyw) it.next()).b;
                        if (etyuVar == null) {
                            etyuVar = etyu.a;
                        }
                        int iA = etyt.a(etyuVar.c);
                        if (iA == 0 || iA != 4) {
                            linkedHashMapJ.put(etyuVar.b, etyuVar);
                        }
                    }
                    return linkedHashMapJ;
                }
            }, eoscVar);
            this.g = listenableFutureF;
            eork.r(listenableFutureF, new ebxy(this), eoscVar);
            return listenableFutureF;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File b() {
        ebyd ebydVar = this.a;
        return new File(ebydVar.s(), ebye.a(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        synchronized (this.b) {
            ListenableFuture listenableFuture = this.g;
            if (listenableFuture != null) {
                listenableFuture.cancel(false);
                this.g = null;
                Log.d("MetadataFetcher", "Cancel metadata fetch future of " + this.e);
            }
        }
    }
}
