package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.content.DialogInterface;
import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;

import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.modules.skin.p130c.DateTimeUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.text.DecimalFormat;

/* renamed from: com.sds.android.ttpod.component.d.a.f */
/* loaded from: classes.dex */
public class MediaInfoDialog extends ScrollableDialog {

    /* renamed from: a */
    private View view2;

    public MediaInfoDialog(Context context, final MediaItem mediaItem, final DialogInterface.OnDismissListener onDismissListener) {
        super(context);
        bindViews3(context, mediaItem);
        setTitle(R.string.media_info);
        setOKCancelButton(R.string.edit, new OnClickListener<MediaInfoDialog>() { // from class: com.sds.android.ttpod.component.d.a.f.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MediaInfoDialog mediaInfoDialog) {

                PopupsUtils.showPopup(MediaInfoDialog.this.getContext(), mediaItem, onDismissListener);
            }
        }, R.string.cancel, (OnClickListener) null);
        setOnDismissListener(onDismissListener);
    }

    /* renamed from: a */
    private void bindViews3(Context context, MediaItem mediaItem) {
        bindViews2(this.view2, R.id.title, R.string.media_info_label_title, mediaItem.getTitle());
        bindViews2(this.view2, R.id.artist, R.string.media_info_label_artist, TTTextUtils.validateString(context, mediaItem.getArtist()));
        bindViews2(this.view2, R.id.album, R.string.media_info_label_album, TTTextUtils.validateString(context, mediaItem.getAlbum()));
        bindViews2(this.view2, R.id.genre, R.string.media_info_label_genre, TTTextUtils.validateString(context, mediaItem.getGenre()));
        bindViews2(this.view2, R.id.time, R.string.media_info_label_time, DateTimeUtils.formatMillis(mediaItem.getDuration().intValue()));
        bindViews2(this.view2, R.id.size, R.string.media_info_label_size, Formatter.formatFileSize(context, FileUtils.getFolderSize(mediaItem.getLocalDataSource())));
        bindViews2(this.view2, R.id.format, R.string.media_info_label_format, FileUtils.getSuffix(mediaItem.getLocalDataSource()));
        bindViews2(this.view2, R.id.year, R.string.media_info_label_year, String.valueOf(mediaItem.getYear()));
        bindViews2(this.view2, R.id.bitrate, R.string.media_info_label_bitrate, context.getString(R.string.media_info_content_bitrate, mediaItem.getBitRate()));
        bindViews2(this.view2, R.id.track, R.string.media_info_label_track, String.valueOf(mediaItem.getTrack()));
        bindViews2(this.view2, R.id.samplerate, R.string.media_info_label_samplerate, context.getString(R.string.media_info_content_samplerate, new DecimalFormat("####.0").format(mediaItem.getSampleRate().intValue() / 1000.0f)));
        bindViews2(this.view2, R.id.channel, R.string.media_info_label_channel, String.valueOf(mediaItem.getChannels()));
        ((TextView) this.view2.findViewById(R.id.path_content)).setText(mediaItem.getLocalDataSource());
        ((TextView) this.view2.findViewById(R.id.comment_content)).setText(mediaItem.getComment());
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ScrollableDialog
    /* renamed from: b */
    protected View getViewValue(Context context) {
        this.view2 = View.inflate(context, R.layout.dialog_media_info, null);
        return this.view2;
    }

    /* renamed from: a */
    private void bindViews2(View view, int i, int i2, CharSequence charSequence) {
        View findViewById = view.findViewById(i);
        ((TextView) findViewById.findViewById(R.id.label)).setText(i2);
        ((TextView) findViewById.findViewById(R.id.content)).setText(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: b */
    public MediaInfoDialog getDialog() {
        return this;
    }
}
