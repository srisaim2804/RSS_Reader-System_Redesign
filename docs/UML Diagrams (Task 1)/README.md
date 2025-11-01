# The major subsystems of the app are as follows:

- `Subscription and Content Subsystem` : This is where new feed is added to the reader. The feed can be fetched from a URL or imported via a Google Takeout ZIP or OPML format file. You can also export your subscriptions to an xml. The system also displays the 10 most recent articles when you add a new feed. Now that you’ve added a feed, you can read the articles from it or follow the link to the original site. The system only supports RSS feed formats.

- `Feed Organization Subsystem`: Now that you have a lot of feeds and articles to comb through, you want some way to order them. Rudra has provided you with the ability to star articles, mark them as read and organize them into folders. You can also share these articles through Facebook, Twitter and Email. You can also search for articles based on their name/content (its quite primitive though).

- `User Management Subsystem` : Self-explanatory. The Rudra (the admin) can add, delete and update users. Users can also change their password.