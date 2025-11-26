const express = require('express');
const path = require('path');
const app = express();
const cors = require('cors');

// Set view engine
app.set('view engine', 'ejs');
app.set('views', path.join(__dirname, 'views'));

// Serve static files (CSS, images, etc.)
app.use(express.static(path.join(__dirname, 'public')));

// Middleware for parsing POST request data
app.use(express.urlencoded({ extended: true }));
app.use(express.json());
app.use(cors());


let jobListings = [
    {
        title: "Retail Assistant",
        companyName: "Discount Retailers",
        hours: "Less than 15 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Communication",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Delivery Driver",
        companyName: "Fast Delivery Services",
        hours: "15-25 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Time management & professionalism",
        qualifications: "A-levels or Level 3 BTEC"
    },

    {
        title: "Janitor",
        companyName: "CleanCo Services",
        hours: "Less than 15 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Interpersonal & collaboration",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Warehouse Operative",
        companyName: "Logistics Hub Ltd.",
        hours: "15-25 hours",
        location: "5-10 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Problem solving & critical thinking",
        qualifications: "A-levels or Level 3 BTEC"
    },

    {
        title: "Cleaning Crew Member",
        companyName: "Clean Solutions",
        hours: "Less than 15 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Time management & professionalism",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Customer Support Associate",
        companyName: "Help Desk Solutions",
        hours: "15-25 hours",
        location: "Remote",
        type: "Part-Time",
        workMode: "Remote",
        skills: "Communication",
        qualifications: "Bachelor’s degree or Level 5"
    },

    {
        title: "Call Center Representative",
        companyName: "TeleSupport Services",
        hours: "More than 25 hours",
        location: "Remote",
        type: "Full-Time",
        workMode: "Remote",
        skills: "Communication",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Barista",
        companyName: "Fresh Brew Café",
        hours: "Less than 15 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Interpersonal & collaboration",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Security Guard",
        companyName: "SecureCo",
        hours: "15-25 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Problem solving & critical thinking",
        qualifications: "GCSEs, Level one vocational or lower"
    },

    {
        title: "Waiter",
        companyName: "Gourmet Dining",
        hours: "Less than 15 hours",
        location: "Within 5 miles",
        type: "Part-Time",
        workMode: "In-person",
        skills: "Communication, Interpersonal & collaboration",
        qualifications: "GCSEs, Level one vocational or lower"
    },
   
];

// Render the Job Listings Page
app.get('/joblistings', (req, res) => {
    res.render('joblistings', { jobListings: jobListings });
});


app.post('/filter-jobs', (req, res) => {
    const { hours, location, type, workMode, skills, qualifications } = req.body;

    console.log('Received filters:', req.body); // Log the received filters for debugging

    let filteredJobs = jobListings;

    // Helper function for case-insensitive and whitespace-trimmed comparison
    const normalize = (str) => str ? str.trim().toLowerCase() : "";

    console.log("Initial Jobs:", filteredJobs); // Log the initial jobs before any filtering

    // Apply filtering logic to the job listings
    if (hours) {
        console.log(`Filtering by hours: ${hours}`);

        // Log the normalized filter value and job listing values for comparison
        filteredJobs = filteredJobs.filter(job => {
            const normalizedJobHours = normalize(job.hours);
            const normalizedFilterHours = normalize(hours);
            console.log(`Normalizing filter hours: ${hours}`);
            console.log(`Normalized hours: ${normalizedJobHours} == ${normalizedFilterHours}`);
            return normalizedJobHours === normalizedFilterHours;
        });
    }
    if (location) {
        console.log(`Filtering by location: ${location}`);
        filteredJobs = filteredJobs.filter(job => {
            const normalizedJobLocation = normalize(job.location);
            const normalizedFilterLocation = normalize(location);
            console.log(`Normalizing filter location: ${location}`);
            console.log(`Normalized location: ${normalizedJobLocation} == ${normalizedFilterLocation}`);
            return normalizedJobLocation === normalizedFilterLocation;
        });
    }
    if (type) {
        console.log(`Filtering by type: ${type}`);
        filteredJobs = filteredJobs.filter(job => {
            const normalizedJobType = normalize(job.type);
            const normalizedFilterType = normalize(type);
            console.log(`Normalizing filter type: ${type}`);
            console.log(`Normalized type: ${normalizedJobType} == ${normalizedFilterType}`);
            return normalizedJobType === normalizedFilterType;
        });
    }
    if (workMode) {
        console.log(`Filtering by work mode: ${workMode}`);
        filteredJobs = filteredJobs.filter(job => {
            const normalizedJobWorkMode = normalize(job.workMode);
            const normalizedFilterWorkMode = normalize(workMode);
            console.log(`Normalizing filter work mode: ${workMode}`);
            console.log(`Normalized work mode: ${normalizedJobWorkMode} == ${normalizedFilterWorkMode}`);
            return normalizedJobWorkMode === normalizedFilterWorkMode;
        });
    }
    if (skills) {
        console.log(`Filtering by skills: ${skills}`);
        filteredJobs = filteredJobs.filter(job => {
            // Normalize and split job skills into an array
            const jobSkills = job.skills.split(',').map(skill => normalize(skill));
    
            // Normalize the filter skill
            const normalizedFilterSkills = normalize(skills);
    
            console.log(`Normalizing filter skills: ${skills}`);
            console.log(`Normalized job skills: ${jobSkills} == ${normalizedFilterSkills}`);
    
            // Check if the filter skill is included in the job skills
            return jobSkills.includes(normalizedFilterSkills);
        });
    }
    
    
    if (qualifications) {
        console.log(`Filtering by qualifications: ${qualifications}`);
        filteredJobs = filteredJobs.filter(job => {
            const normalizedJobQualifications = normalize(job.qualifications);
            const normalizedFilterQualifications = normalize(qualifications);
            console.log(`Normalizing filter qualifications: ${qualifications}`);
            console.log(`Normalized qualifications: ${normalizedJobQualifications} == ${normalizedFilterQualifications}`);
            return normalizedJobQualifications === normalizedFilterQualifications;
        });
    }

    // Check filtered jobs
    console.log('Filtered jobs:', filteredJobs);

    // Send back the filtered job listings as JSON
    res.json(filteredJobs);
});



// Render other pages

app.get('/', (req, res) => {
    res.render('home');  
});

app.get('/login', (req, res) => {
    res.render('login');
});

app.get('/training', (req, res) => {
    res.render('training');
});

app.get('/skilldevelopment', (req, res) => {
    res.render('skilldevelopment');
});

app.get('/cv', (req, res) => {
    res.render('cv');
});

// Start the server
app.listen(4000, () => {
    console.log("Server is running on http://localhost:4000");
});
