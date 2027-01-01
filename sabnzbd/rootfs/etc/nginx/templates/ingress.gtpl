server {
    listen {{ .interface }}:{{ .port }} default_server;

    include /etc/nginx/includes/server_params.conf;
    include /etc/nginx/includes/proxy_params.conf;

    # Home Assistant compresses for the browser, and would unpack this first.
    gzip off;

    location / {
        allow   172.30.32.2;
        deny    all;

        proxy_pass http://backend;
        absolute_redirect off;
        proxy_redirect http://127.0.0.1:8080/ {{ .entry }}/;
        proxy_redirect /sabnzbd/ {{ .entry }}/sabnzbd/;
        proxy_redirect /sabnzbd/wizard/ {{ .entry }}/sabnzbd/wizard/;

        sub_filter_once off;
        sub_filter_types *;
        sub_filter //sabnzbd.org //sabnzbd.org;
        sub_filter /sabnzbd {{ .entry }}/sabnzbd;
    }
}
