package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class codk implements cnpf {
    public static final /* synthetic */ int b = 0;
    private final cmfo d;
    private final cmqj e;
    private final fcsu f;
    private final Context g;
    private final codp h;
    private static final cqce c = cqce.g("Bugle", "PartTableDetectionHeuristic");
    static final cczv a = cdag.q(153021568, "restore_settings_after_bugle_wipeout");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public codk(Context context, cmgk cmgkVar, cmqj cmqjVar, fcsu fcsuVar) {
        this.g = context;
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.PART_WIPEOUT_HEURISTIC);
        cmggVarC.f(codm.a);
        cmfo cmfoVarA = cmgkVar.a(cmggVarC.a());
        this.d = cmfoVarA;
        this.e = cmqjVar;
        this.f = fcsuVar;
        this.h = new codp(context, cmfoVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b() {
        this.h.a(Uri.parse("content://mms/2047483647/part"), new codo() { // from class: codj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.codo
            public final Object a(Object obj, Uri uri, String str) {
                int i = codk.b;
                codl codlVar = (codl) ((codm) obj).toBuilder();
                String string = uri.toString();
                codlVar.copyOnWrite();
                codm codmVar = (codm) codlVar.instance;
                string.getClass();
                codmVar.b = string;
                codlVar.copyOnWrite();
                codm codmVar2 = (codm) codlVar.instance;
                str.getClass();
                codmVar2.c = str;
                return (codm) codlVar.build();
            }
        });
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #2 {all -> 0x012a, blocks: (B:12:0x007b, B:14:0x0081, B:15:0x00ca), top: B:47:0x007b, outer: #1 }] */
    @Override // defpackage.cnpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional a() {
        final Optional optionalOf;
        try {
            if (this.e.t(ContentUris.withAppendedId(Telephony.Mms.CONTENT_URI, 2047483647L)) != null) {
                cqbd cqbdVarE = c.e();
                cqbdVarE.I("Message id used in the part table detection heuristic exists for real. Abandoning the heuristic.");
                cqbdVarE.r();
                ((ains) this.f.b()).c("Bugle.Wipeout.PartTable.ConflictingMmsMessage");
                cmfo cmfoVar = this.d;
                codm codmVar = (codm) cmfoVar.l();
                if (!TextUtils.isEmpty(codmVar.b)) {
                    this.g.getContentResolver().delete(Uri.parse(codmVar.b), null, null);
                    cmfoVar.n();
                }
                return Optional.empty();
            }
            codm codmVar2 = (codm) this.d.l();
            Cursor cursorQuery = this.g.getContentResolver().query(Uri.parse("content://mms/2047483647/part"), new String[]{"_id", "_data"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        codl codlVar = (codl) codm.a.createBuilder();
                        String string = cursorQuery.getString(1);
                        codlVar.copyOnWrite();
                        codm codmVar3 = (codm) codlVar.instance;
                        string.getClass();
                        codmVar3.c = string;
                        String string2 = cmqj.a.buildUpon().appendPath(Integer.toString(cursorQuery.getInt(0))).build().toString();
                        codlVar.copyOnWrite();
                        codm codmVar4 = (codm) codlVar.instance;
                        string2.getClass();
                        codmVar4.b = string2;
                        optionalOf = Optional.of((codm) codlVar.build());
                    } else {
                        optionalOf = Optional.empty();
                    }
                } finally {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (optionalOf.isPresent()) {
                if (((Boolean) a.e()).booleanValue() && codmVar2.b.isEmpty()) {
                    this.d.m(new ejvr() { // from class: codi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            int i = codk.b;
                            return optionalOf.get();
                        }
                    });
                }
                return Optional.of(false);
            }
            if (TextUtils.isEmpty(codmVar2.b)) {
                c.p("Previous content provider uri is empty. Wipeout inconclusive.");
                b();
                return Optional.empty();
            }
            this.d.n();
            b();
            return Optional.of(true);
        } catch (evtj e) {
            ((ains) this.f.b()).c("Bugle.Wipeout.PartTable.InvalidProto");
            throw new RuntimeException("PartTableBasedWipeoutDetectionHeuristic is unable to access data in the data store.", e);
        }
    }
}
