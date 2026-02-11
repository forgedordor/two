package androidx.car.app.navigation.model;

import androidx.car.app.model.ActionStrip;
import defpackage.cmb;
import defpackage.cpp;
import defpackage.cqj;
import defpackage.cqk;
import j$.util.Objects;

/* compiled from: PG */
@cmb
/* loaded from: classes.dex */
public final class MapWithContentTemplate implements cpp {
    private final ActionStrip mActionStrip;
    private final cpp mContentTemplate;
    private final MapController mMapController;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private MapWithContentTemplate() {
        this.mMapController = null;
        this.mContentTemplate = new cqj();
        this.mActionStrip = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapWithContentTemplate)) {
            return false;
        }
        MapWithContentTemplate mapWithContentTemplate = (MapWithContentTemplate) obj;
        return Objects.equals(this.mContentTemplate, mapWithContentTemplate.mContentTemplate) && Objects.equals(this.mMapController, mapWithContentTemplate.mMapController) && Objects.equals(this.mActionStrip, mapWithContentTemplate.mActionStrip);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpp getContentTemplate() {
        return this.mContentTemplate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MapController getMapController() {
        return this.mMapController;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return Objects.hash(this.mMapController, this.mContentTemplate, this.mActionStrip);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    MapWithContentTemplate(cqk cqkVar) {
        MapController mapController = cqkVar.a;
        this.mMapController = null;
        cpp cppVar = cqkVar.b;
        this.mContentTemplate = null;
        ActionStrip actionStrip = cqkVar.c;
        this.mActionStrip = null;
    }
}
